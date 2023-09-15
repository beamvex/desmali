package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFile;

@Service(value = "Class Name Source Processor")
@Order(value = 10)
public class ClassNameSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    srcFile.setClazzName(srcFile.getRelativePath().replace('\\', '.').replace(".smali", ""));

    return true;
  }
}
