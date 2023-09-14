package com.beamvex.desmali.services;

import com.beamvex.desmali.model.SourceFile;

public interface SourceFileProcessor {

  boolean processFile(SourceFile srcFile);
}
