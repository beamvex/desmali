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
import com.beamvex.desmali.services.nestedlines.NestedLinesProcessor;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Smali Source Processor")
@Order(value = 1000)
public class SmaliSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private ExceptionSoftner softner;

  @Autowired private List<NestedLinesProcessor> processors;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    for (Field nested : srcFile.getFields()) {

      for (NestedLinesProcessor processor : processors) {
        if (!processor.processNestedLines(srcFile, nested)) {
          return false;
        }
      }
    }

    for (Method nested : srcFile.getMethods()) {

      for (NestedLinesProcessor processor : processors) {
        if (!processor.processNestedLines(srcFile, nested)) {
          return false;
        }
      }
    }

    return true;
  }
}
