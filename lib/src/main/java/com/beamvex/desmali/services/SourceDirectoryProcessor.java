package com.beamvex.desmali.services;

import java.io.File;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.model.DataModelService;

@Service
public class SourceDirectoryProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private DesmaliConfig config;

  @Autowired private DataModelService dataModel;

  @Autowired private OrderedSourceFileProcessor processor;

  public void process() {
    for (String srcFolder : config.getSrcFolder()) {
      LOG.info("Processing Source files in {}", srcFolder);

      File baseDir = new File(srcFolder);
      Iterator<File> it = FileUtils.iterateFiles(baseDir, null, true);
      while (it.hasNext()) {
        File current = it.next();

        LOG.debug("Processing file: {}", current);

        String fileName =
            current.getAbsolutePath().substring(baseDir.getAbsolutePath().length() + 1);

        SourceFile srcFile = new SourceFile();

        srcFile.setBaseDir(baseDir);
        srcFile.setSourceFile(current);
        srcFile.setRelativePath(fileName);

        if (processor.processFile(srcFile)) {
          dataModel.getSourceFiles().getFiles().put(fileName, srcFile);
        }
      }
    }
  }
}
