package com.beamvex.desmali.services.model;

import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFiles;

@Service
public class DataModelService {

  private final SourceFiles sourceFiles = new SourceFiles();

  public SourceFiles getSourceFiles() {
    return sourceFiles;
  }
}
