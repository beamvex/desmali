package com.beamvex.desmali.services;

import java.io.File;

public interface SourceFileProcessor {

  boolean processFile(File baseDir, File current);
}
