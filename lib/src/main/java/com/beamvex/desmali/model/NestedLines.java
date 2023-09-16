package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class NestedLines extends TokenisedLines {

  private final List<TokenisedLines> nestedLines = new ArrayList<>();

  public List<TokenisedLines> getNestedLines() {
    return nestedLines;
  }
}
