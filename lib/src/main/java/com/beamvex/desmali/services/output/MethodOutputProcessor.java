package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Modifier;
import org.eclipse.jdt.core.dom.Block;
import org.eclipse.jdt.core.dom.Initializer;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.SingleVariableDeclaration;
import org.eclipse.jdt.core.dom.Type;
import org.eclipse.jdt.core.dom.TypeDeclaration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.Param;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service
public class MethodOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;

  @Autowired MethodBodyOutputProcessor methodBodyOutputProcessor;

  public boolean processMethod(Method method, TypeDeclaration td, SourceFile srcFile) {

    try {
      if (method.isInitailizer()) {
        Initializer md = outputUtils.getAst().newInitializer();
        td.bodyDeclarations().add(md);

        if (method.isStaticModifier()) {

          md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.STATIC));
          LOG.trace(" adding modifier {}", md.modifiers());
        }

        Block block = outputUtils.getAst().newBlock();

        methodBodyOutputProcessor.processMethod(method, block, srcFile);

        md.setBody(block);
      } else {
        MethodDeclaration md = outputUtils.getAst().newMethodDeclaration();

        if (method.isConstructor()) {
          md.setConstructor(true);
        }

        if (method.getAccessModifier() == null) {
          LOG.error("broke {} {}", srcFile.getFQName(), method.getName());
        }

        switch (method.getAccessModifier()) {
          case PRIVATE:
            md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PRIVATE));
            break;
          case PROTECTED:
            md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PROTECTED));
            break;
          case PUBLIC:
            md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PUBLIC));
            break;
        }

        if (method.isStaticModifier()) {

          md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.STATIC));
          LOG.trace(" adding modifier {}", md.modifiers());
        }

        if (method.isNativeModifier()) {

          md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.NATIVE));
          LOG.trace(" adding modifier {}", md.modifiers());
        }

        if (StringUtils.isEmpty(method.getName())) {

        } else {
          md.setName(outputUtils.getAst().newSimpleName(method.getName()));
        }

        if (!method.isReturnVoid() && !method.isConstructor()) {
          LOG.debug("return type of {} {}", method.getName(), method.getReturnType());
          Named returnNamed = method.getReturnType();

          Type returnType = outputUtils.typeOf(returnNamed);

          md.setReturnType2(returnType);
        }

        for (Param param : method.getParameters()) {

          SingleVariableDeclaration paramVar = outputUtils.getAst().newSingleVariableDeclaration();

          paramVar.setType(outputUtils.typeOf(param.getType()));
          paramVar.setName(outputUtils.getAst().newSimpleName(param.getName()));

          md.parameters().add(paramVar);
        }

        if (method.isHasBody()) {

          Block block = outputUtils.getAst().newBlock();
          methodBodyOutputProcessor.processMethod(method, block, srcFile);
          md.setBody(block);
        }
        td.bodyDeclarations().add(md);
      }
    } catch (IllegalArgumentException iae) {
      LOG.error("method failed: {} {}", method, srcFile);
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
