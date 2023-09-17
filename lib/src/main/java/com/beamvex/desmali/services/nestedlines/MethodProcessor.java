package com.beamvex.desmali.services.nestedlines;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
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

      LOG.info("{}", nestedLines.getTokenisedLines().get(0));
    }

    return true;
  }
}
