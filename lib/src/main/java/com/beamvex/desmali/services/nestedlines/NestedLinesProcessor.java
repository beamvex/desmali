package com.beamvex.desmali.services.nestedlines;

import com.beamvex.desmali.model.NestedLines;
import com.beamvex.desmali.model.SourceFile;

public interface NestedLinesProcessor {

  boolean processNestedLines(SourceFile srcFile, NestedLines nestedLines);
}
