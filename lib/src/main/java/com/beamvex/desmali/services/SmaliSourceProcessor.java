package com.beamvex.desmali.services;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service(value = "Smali Source Processor")
@Order(value = 1000)
public class SmaliSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private ExceptionSoftner softner;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.info("processing file {}", srcFile.getRelativePath());

    try {
      srcFile
          .getRawLines()
          .addAll(FileUtils.readLines(srcFile.getSourceFile(), StandardCharsets.UTF_8));
    } catch (IOException e) {
      softner.soften(e);
    }

    return true;
  }
}
