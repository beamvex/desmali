package com.beamvex.desmali.services.nestedlines;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.beamvex.desmali.services.utils.NamedProcessor;
import com.beamvex.desmali.services.utils.Utils;

@Service
@Order(value = 1000)
public class MethodBodyProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired Utils utils;

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired private NamedProcessor namedProcessor;

  public boolean processBody(SourceFile srcFile, Method method) {
    LOG.debug("{}", method.getTokenisedLines().get(0));

    try {
      boolean first = true;
      for (List<String> line : method.getTokenisedLines()) {
        if (first) {
          first = false;
        } else {
          String firstToken = line.get(0);

          if (":".equals(firstToken)) {

            utils.print(line);

          } else if ("goto".equals(firstToken)) {

            utils.print(line);

          } else if (firstToken.startsWith(".catch")) {

            utils.print(line);

          } else if (firstToken.startsWith("if")) {

            utils.print(line);
          } else if (firstToken.startsWith("return")) {

            utils.print(line);
          } else if (firstToken.startsWith("throw")) {

            utils.print(line);
          }
        }
      }
    } catch (Throwable t) {
      LOG.error("import class failed: {} {}", method, srcFile);
      exceptionSoftner.soften(t);
    }

    return true;
  }
}
