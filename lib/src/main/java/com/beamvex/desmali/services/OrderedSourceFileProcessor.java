package com.beamvex.desmali.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFile;

@Service
public class OrderedSourceFileProcessor {

  @Autowired private List<SourceFileProcessor> processors;

  boolean processFile(SourceFile srcFile) {
    for (SourceFileProcessor entry : processors) {
      if (!entry.processFile(srcFile)) {
        return false;
      }
    }

    return true;
  }
}
