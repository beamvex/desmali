package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.SourceFile;

@Service(value = "Filter Source Processor")
@Order(value = 500)
public class FilterSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private DesmaliConfig config;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getFQName());

    for (String filter : config.getFilter()) {
      if (srcFile.getFQName().startsWith(filter)) {
        if (!srcFile.getFQName().contains("package-info")) {
          return true;
        }
      }
    }

    return false;
  }
}
