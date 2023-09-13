package com.beamvex.desmali.services;

import java.io.File;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.Config;

@Service
public class SourceDirectoryProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired Config config;

  public void process() {
    for (String srcFolder : config.getSrcFolder()) {
      LOG.info("Processing Source files in {}", srcFolder);

      Iterator<File> it = FileUtils.iterateFiles(new File(srcFolder), null, true);
      while (it.hasNext()) {
        File current = it.next();
        LOG.info("Processing file: {}", current);
      }
    }
  }
}
