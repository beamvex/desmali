package com.beamvex.desmali.services;

import java.io.File;
import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

@Service(value = "Smali Source Processor")
@Order(value = 1000)
public class SmaliSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Override
  public boolean processFile(File baseDir, File current) {

    String fileName = current.getAbsolutePath().substring(baseDir.getAbsolutePath().length());

    LOG.info("Processing File {}", fileName);

    return false;
  }
}
