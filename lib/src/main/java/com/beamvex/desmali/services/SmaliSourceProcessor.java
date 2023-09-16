package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Smali Source Processor")
@Order(value = 1000)
public class SmaliSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private ExceptionSoftner softner;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    for (NestedLines nested : srcFile.getNestedLines()) {
      for (List<String> tokenLine : nested.getTokenisedLines()) {
        StringBuilder sb = new StringBuilder();
        for (String token : tokenLine) {
          if (sb.length() > 0) {
            sb.append(" ");
          }
          sb.append(token);
        }
        LOG.debug("{}", sb);
        break;
      }
    }

    return true;
  }
}
