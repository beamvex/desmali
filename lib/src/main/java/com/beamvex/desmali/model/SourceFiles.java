package com.beamvex.desmali.model;

import java.util.HashMap;
import java.util.Map;

public class SourceFiles {

  private final Map<String, SourceFile> files = new HashMap<>();

  public Map<String, SourceFile> getFiles() {
    return files;
  }
}
