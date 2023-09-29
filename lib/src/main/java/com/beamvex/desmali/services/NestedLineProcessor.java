package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Field;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.Tokeniser;

@Service(value = "Nested Line Source Processor")
@Order(value = 750)
public class NestedLineProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private Tokeniser tokeniser;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    Method currentMethod = null;
    Field currentField = null;

    for (List<String> tokenLine : srcFile.getTokenisedLines()) {

      String firstToken = tokenLine.get(0);

      LOG.debug("{}", firstToken);

      if (firstToken.equals(".field")) {
        currentField = new Field();
        srcFile.getFields().add(currentField);
      }

      if (firstToken.equals(".method")) {
        currentField = null;
        currentMethod = new Method();
        srcFile.getMethods().add(currentMethod);
      }

      if (firstToken.equals(".end")) {
        String secondToken = tokenLine.get(1);
        if (secondToken.equals("field")) {
          currentField = null;
        }

        if (secondToken.equals("method")) {
          currentField = null;
          currentMethod = null;
        }
      }

      if (currentField != null) {
        currentField.getTokenisedLines().add(tokenLine);
      } else if (currentMethod != null) {
        currentMethod.getTokenisedLines().add(tokenLine);
      }
    }

    return true;
  }
}
