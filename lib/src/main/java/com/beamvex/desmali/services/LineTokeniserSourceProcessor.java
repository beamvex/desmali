package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Line Tokeniser Source Processor")
@Order(value = 700)
public class LineTokeniserSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private ExceptionSoftner softner;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    for (String line : srcFile.getRawLines()) {

      List<String> tokens = Arrays.asList(line.split(" "));

      srcFile.getTokenisedLines().add(tokens);
    }

    return true;
  }
}
