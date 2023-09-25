package com.beamvex.desmali.services.output;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.SourceFileProcessor;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.helger.jcodemodel.JCodeModel;
import com.helger.jcodemodel.JCodeModelException;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JPackage;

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

      JCodeModel codeModel = new JCodeModel();

      String clazzName = srcFile.getName();
      String pkgName = srcFile.getPackageName();

      JPackage pkg = codeModel._package(pkgName);
      JDefinedClass clazz = pkg._class(clazzName);

      LOG.debug("processing class {} {}", clazz, pkg);

      /*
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
      */

      if (srcFile.getExtendClass() != null) {

        Named superClazzName = srcFile.getExtendClass();

        JDefinedClass superClazz = codeModel._class(superClazzName.getFQName());

        clazz._extends(superClazz);
      }

      for (Named inter : srcFile.getImplementsClazz()) {
        JDefinedClass impls = codeModel._class(inter.getFQName());

        clazz._extends(impls);
      }

      /*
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
      */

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

      File outDir = new File(config.getDestFolder());

      codeModel.build(outDir);

      return true;
    } catch (IllegalArgumentException iae) {
      LOG.error("class failed: {}", srcFile);
      exceptionSoftner.soften(iae);
    } catch (IOException e) {
      LOG.error("class failed: {}", srcFile);
      exceptionSoftner.soften(e);
    } catch (JCodeModelException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
    return false;
  }
}
