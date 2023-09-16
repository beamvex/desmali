package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.Tokeniser;

@Service(value = "Nest Line Source Processor")
@Order(value = 750)
public class NestedLineProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private Tokeniser tokeniser;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    Stack<NestedLines> current = new Stack<>();

    for (List<String> tokenLine : srcFile.getTokenisedLines()) {

      String firstToken = tokenLine.get(0);

      LOG.debug("{}", firstToken);

      if ((firstToken.equals(".field") || firstToken.equals(".method")) && !current.isEmpty()) {
        current.pop();
      }

      if (firstToken.equals(".field")
          || firstToken.equals(".method")
          || firstToken.equals(".annotation")) {
        if (current.isEmpty()) {
          current.push(new NestedLines());
          srcFile.getNestedLines().add(current.peek());
        } else {
          NestedLines newLines = new NestedLines();
          newLines.setParent(current.peek());
          current.peek().getNestedLines().add(newLines);
          current.push(newLines);
        }
      }

      if (!current.isEmpty()) {
        current.peek().getTokenisedLines().add(tokenLine);
      }

      if (firstToken.equals(".end field")
          || firstToken.equals(".end method")
          || firstToken.equals(".end annotation")) {
        current.pop();
      }
    }

    return true;
  }
}
