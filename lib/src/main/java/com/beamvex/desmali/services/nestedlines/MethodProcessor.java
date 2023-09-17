package com.beamvex.desmali.services.nestedlines;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.AccessModifier;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.SourceFile;

@Service
@Order(value = 1000)
public class MethodProcessor implements NestedLinesProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Override
  public boolean processNestedLines(SourceFile srcFile, NestedLines nestedLines) {
    if (nestedLines instanceof Method) {

      Method method = (Method) nestedLines;
      LOG.info("{}", method.getTokenisedLines().get(0));

      boolean first = true;
      boolean methodName = true;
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
          } else if ("(".equals(token)) {
            methodName = false;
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
          }
        }
      }
    }

    return true;
  }
}
