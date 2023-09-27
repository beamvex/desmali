package com.beamvex.desmali.services.nestedlines;

import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.model.TokenisedLines;

public interface NestedLinesProcessor {

  boolean processNestedLines(SourceFile srcFile, TokenisedLines nestedLines);
}
