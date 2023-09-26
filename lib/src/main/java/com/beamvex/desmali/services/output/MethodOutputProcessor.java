package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.helger.jcodemodel.JBlock;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JMethod;
import com.helger.jcodemodel.JMod;

@Service
public class MethodOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;

  @Autowired MethodBodyOutputProcessor methodBodyOutputProcessor;

  public boolean processMethod(Method method, JDefinedClass clazz, SourceFile srcFile) {

    try {

      JBlock body = null;

      if (method.isInitailizer()) {

        if (method.isStaticModifier()) {

          body = clazz.init();
        } else {
          body = clazz.instanceInit();
        }

      } else {

        JMethod jcmethod = null;

        if (method.getAccessModifier() == null) {
          LOG.error("broke {} {}", srcFile.getFQName(), method.getName());
        }

        int mods = 0;
        switch (method.getAccessModifier()) {
          case PRIVATE:
            mods |= JMod.PRIVATE;
            break;
          case PROTECTED:
            mods |= JMod.PROTECTED;
            break;
          case PUBLIC:
            mods |= JMod.PUBLIC;
            break;
        }

        if (method.isConstructor()) {
          jcmethod = clazz.constructor(mods);
        } else {
          jcmethod = clazz.method(mods, outputUtils.getCodeModel().VOID, method.getName());
        }

        /*
        if (method.isStaticModifier()) {

          md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.STATIC));
          LOG.trace(" adding modifier {}", md.modifiers());
        }

        if (method.isNativeModifier()) {

          md.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.NATIVE));
          LOG.trace(" adding modifier {}", md.modifiers());
        }

        if (StringUtils.isEmpty()) {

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
        */
      }

      methodBodyOutputProcessor.processMethod(method, body, srcFile);

    } catch (IllegalArgumentException iae) {
      LOG.error("method failed: {} {}", method, srcFile);
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
