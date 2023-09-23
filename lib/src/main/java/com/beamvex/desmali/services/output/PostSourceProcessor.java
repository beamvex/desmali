package com.beamvex.desmali.services.output;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import org.apache.commons.io.FileUtils;
import org.eclipse.jdt.core.dom.CompilationUnit;
import org.eclipse.jdt.core.dom.ImportDeclaration;
import org.eclipse.jdt.core.dom.Name;
import org.eclipse.jdt.core.dom.PackageDeclaration;
import org.eclipse.jdt.core.dom.TypeDeclaration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.Field;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.SourceFileProcessor;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Post Source Processor")
@Order(value = 5000)
public class PostSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired DesmaliConfig config;

  @Autowired OutputUtils outputUtils;

  @Autowired MethodOutputProcessor methodOutputProcessor;

  @Autowired FieldOutputProcessor fieldOutputProcessor;

  @Override
  public boolean processFile(SourceFile srcFile) {
    try {
      String clazz = srcFile.getName();
      String pkg = srcFile.getPackageName();

      Name pkgname = outputUtils.getAst().newName(pkg);

      LOG.debug("processing class {} {}", clazz, pkg);

      CompilationUnit cu = outputUtils.getAst().newCompilationUnit();

      PackageDeclaration p1 = outputUtils.getAst().newPackageDeclaration();
      p1.setName(pkgname);
      cu.setPackage(p1);

      for (Named importClazz : srcFile.getImports()) {

        ImportDeclaration id = outputUtils.getAst().newImportDeclaration();
        try {
          id.setName(outputUtils.getAst().newName(importClazz.getFQName()));
        } catch (IllegalArgumentException iae) {
          LOG.error("import class failed: {} {}", importClazz, srcFile);
          exceptionSoftner.soften(iae);
        }
        cu.imports().add(id);
      }

      TypeDeclaration td = outputUtils.getAst().newTypeDeclaration();
      td.setName(outputUtils.getAst().newSimpleName(clazz));

      if (srcFile.getExtendClass() != null) {
        td.setSuperclassType(
            outputUtils
                .getAst()
                .newSimpleType(
                    outputUtils.getAst().newSimpleName(srcFile.getExtendClass().getName())));
      }

      for (Named inter : srcFile.getImplementsClazz()) {
        td.superInterfaceTypes()
            .add(
                outputUtils
                    .getAst()
                    .newSimpleType(outputUtils.getAst().newSimpleName(inter.getName())));
      }

      switch (srcFile.getAccessModifier()) {
        case PRIVATE:
          td.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PRIVATE));
          break;
        case PROTECTED:
          td.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PROTECTED));
          break;
        case PUBLIC:
          td.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PUBLIC));
          break;
      }

      if (srcFile.isFinalModifier()) {

        td.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.FINAL));
        LOG.trace(" adding modifier {}", td.modifiers());
      }

      cu.types().add(td);

      for (NestedLines nested : srcFile.getNestedLines()) {

        if (nested instanceof Method) {
          Method method = (Method) nested;
          methodOutputProcessor.processMethod(method, td, srcFile);
        } else if (nested instanceof Field) {
          Field field = (Field) nested;
          fieldOutputProcessor.processField(field, td, srcFile);
        }
      }

      /*
          MethodDeclaration md = outputUtils.getAst().newMethodDeclaration();
          td.bodyDeclarations().add(md);

          Block block = outputUtils.getAst().newBlock();
          md.setBody(block);

          MethodInvocation mi = outputUtils.getAst().newMethodInvocation();
          mi.setName(outputUtils.getAst().newSimpleName("x"));

          ExpressionStatement e = outputUtils.getAst().newExpressionStatement(mi);
          block.statements().add(e);
      */

      LOG.debug("{}", cu);

      File outDir = new File(config.getDestFolder());

      File destDir =
          new File(outDir, pkg.replace('.', FileSystems.getDefault().getSeparator().charAt(0)));

      destDir.mkdirs();

      File outFile = new File(destDir, clazz + ".java");

      FileUtils.write(outFile, cu.toString(), StandardCharsets.UTF_8);

      return true;
    } catch (IllegalArgumentException iae) {
      LOG.error("class failed: {}", srcFile);
      exceptionSoftner.soften(iae);
    } catch (IOException e) {
      LOG.error("class failed: {}", srcFile);
      exceptionSoftner.soften(e);
    }
    return false;
  }
}
