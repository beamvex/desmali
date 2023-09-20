package com.beamvex.desmali.services;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import org.apache.commons.io.FileUtils;
import org.eclipse.jdt.core.dom.AST;
import org.eclipse.jdt.core.dom.Block;
import org.eclipse.jdt.core.dom.CompilationUnit;
import org.eclipse.jdt.core.dom.ImportDeclaration;
import org.eclipse.jdt.core.dom.Initializer;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.Name;
import org.eclipse.jdt.core.dom.PackageDeclaration;
import org.eclipse.jdt.core.dom.PrimitiveType;
import org.eclipse.jdt.core.dom.SingleVariableDeclaration;
import org.eclipse.jdt.core.dom.Type;
import org.eclipse.jdt.core.dom.TypeDeclaration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.Param;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Post Source Processor")
@Order(value = 5000)
public class PostSourceProcessor implements SourceFileProcessor {

  private final AST ast = AST.newAST(AST.JLS3);

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired DesmaliConfig config;

  @Override
  public boolean processFile(SourceFile srcFile) {
    try {
      String clazz = srcFile.getName();
      String pkg = srcFile.getPackageName();

      Name pkgname = ast.newName(pkg);

      LOG.debug("processing class {} {}", clazz, pkg);

      CompilationUnit cu = ast.newCompilationUnit();

      PackageDeclaration p1 = ast.newPackageDeclaration();
      p1.setName(pkgname);
      cu.setPackage(p1);

      for (Named importClazz : srcFile.getImports()) {

        ImportDeclaration id = ast.newImportDeclaration();
        try {
          id.setName(ast.newName(importClazz.getFQName()));
        } catch (IllegalArgumentException iae) {
          LOG.error("import class failed: {} {}", importClazz, srcFile);
          exceptionSoftner.soften(iae);
        }
        cu.imports().add(id);
      }

      TypeDeclaration td = ast.newTypeDeclaration();
      td.setName(ast.newSimpleName(clazz));

      cu.types().add(td);

      for (NestedLines nested : srcFile.getNestedLines()) {

        if (nested instanceof Method) {
          Method method = (Method) nested;

          try {
            if (method.isInitailizer()) {
              Initializer md = ast.newInitializer();
              td.bodyDeclarations().add(md);

              if (method.isStaticModifier()) {

                md.modifiers().addAll(ast.newModifiers(Modifier.STATIC));
                LOG.trace(" adding modifier {}", md.modifiers());
              }

              Block block = ast.newBlock();
              md.setBody(block);
            } else {
              MethodDeclaration md = ast.newMethodDeclaration();

              if (method.isConstructor()) {
                md.setConstructor(true);
              }

              if (method.getAccessModifier() == null) {
                LOG.error("broke {} {}", srcFile.getFQName(), method.getName());
              }

              switch (method.getAccessModifier()) {
                case PRIVATE:
                  md.modifiers().addAll(ast.newModifiers(Modifier.PRIVATE));
                  break;
                case PROTECTED:
                  md.modifiers().addAll(ast.newModifiers(Modifier.PROTECTED));
                  break;
                case PUBLIC:
                  md.modifiers().addAll(ast.newModifiers(Modifier.PUBLIC));
                  break;
              }

              if (method.isStaticModifier()) {

                md.modifiers().addAll(ast.newModifiers(Modifier.STATIC));
                LOG.trace(" adding modifier {}", md.modifiers());
              }

              if (method.isNativeModifier()) {

                md.modifiers().addAll(ast.newModifiers(Modifier.NATIVE));
                LOG.trace(" adding modifier {}", md.modifiers());
              }

              if (StringUtils.isEmpty(method.getName())) {

              } else {
                md.setName(ast.newSimpleName(method.getName()));
              }

              if (!method.isReturnVoid() && !method.isConstructor()) {
                LOG.debug("return type of {} {}", method.getName(), method.getReturnType());
                Named returnNamed = method.getReturnType();

                Type returnType = typeOf(returnNamed);

                md.setReturnType2(returnType);
              }

              for (Param param : method.getParameters()) {

                SingleVariableDeclaration paramVar = ast.newSingleVariableDeclaration();

                paramVar.setType(typeOf(param.getType()));
                paramVar.setName(ast.newSimpleName(param.getName()));

                md.parameters().add(paramVar);
              }

              if (method.isHasBody()) {

                Block block = ast.newBlock();
                md.setBody(block);
              }
              td.bodyDeclarations().add(md);
            }
          } catch (IllegalArgumentException iae) {
            LOG.error("method failed: {} {}", method, srcFile);
            exceptionSoftner.soften(iae);
          }
        }
      }

      /*
          MethodDeclaration md = ast.newMethodDeclaration();
          td.bodyDeclarations().add(md);

          Block block = ast.newBlock();
          md.setBody(block);

          MethodInvocation mi = ast.newMethodInvocation();
          mi.setName(ast.newSimpleName("x"));

          ExpressionStatement e = ast.newExpressionStatement(mi);
          block.statements().add(e);
      */

      LOG.debug("{}", cu);

      File outDir = new File(config.getDestFolder());

      File destDir =
          new File(outDir, pkg.replaceAll("\\\\.", FileSystems.getDefault().getSeparator()));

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

  private Type typeOf(Named returnNamed) {
    Type returnType;
    String typeName = returnNamed.getName();
    if (returnNamed.isObject()) {
      returnType = ast.newSimpleType(ast.newName(typeName));
    } else {
      returnType = ast.newPrimitiveType(PrimitiveType.toCode(typeName));
    }
    if (returnNamed.isArray()) {
      returnType = ast.newArrayType(returnType);
    }
    if (returnNamed.isArrayOfArrays()) {
      returnType = ast.newArrayType(returnType);
    }
    return returnType;
  }
}
