package com.beamvex.desmali.services.nestedlines;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.AccessModifier;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.model.TokenisedLines;
import com.beamvex.desmali.services.method.ParameterProcessor;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.beamvex.desmali.services.utils.NamedProcessor;
import com.beamvex.desmali.services.utils.Utils;

@Service
@Order(value = 1000)
public class MethodProcessor implements NestedLinesProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired private ParameterProcessor parameterProcessor;
  @Autowired private NamedProcessor namedProcessor;
  @Autowired private MethodBodyProcessor methodBodyProcessor;
  @Autowired Utils utils;

  @Override
  public boolean processNestedLines(SourceFile srcFile, TokenisedLines nestedLines) {
    if (nestedLines instanceof Method) {

      Method method = (Method) nestedLines;
      LOG.debug("{}", utils.lineOfTokens(method.getTokenisedLines().get(0)));

      try {
        boolean first = true;
        boolean methodName = true;
        boolean returnType = false;
        boolean parameters = false;
        for (String token : method.getTokenisedLines().get(0)) {
          if (first) {
            first = false;
          } else {
            AccessModifier access = AccessModifier.of(token);
            if (access != null) {
              method.setAccessModifier(access);
            } else if ("static".equals(token)) {
              method.setStaticModifier(true);
            } else if ("native".equals(token)) {
              method.setNativeModifier(true);
              method.setHasBody(false);
            } else if ("(".equals(token)) {
              methodName = false;
              parameters = true;
            } else if (")".equals(token)) {
              parameters = false;
              returnType = true;
            } else if ("<init>".equals(token)) {
              methodName = false;
              method.setConstructor(true);
              method.setName(srcFile.getName());
            } else if ("<clinit>".equals(token)) {
              methodName = false;
              method.setInitailizer(true);
              method.setName("");
            } else if (methodName) {
              method.setName(token);
            } else if (parameters) {
              parameterProcessor.parseParameters(token, method, srcFile);
            } else if (returnType) {
              if ("V".equals(token)) {
                method.setReturnVoid(true);
              } else {
                method.setReturnType(namedProcessor.parseName(token, srcFile));
              }
            }
          }
        }

        methodBodyProcessor.processBody(srcFile, method);

      } catch (Throwable t) {
        LOG.error("import class failed: {} {}", method, srcFile);
        exceptionSoftner.soften(t);
      }
    }

    return true;
  }
}
