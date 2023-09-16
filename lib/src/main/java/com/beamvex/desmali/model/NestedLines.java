package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class NestedLines extends TokenisedLines {

  private NestedLines parent;
  private final List<NestedLines> nestedLines = new ArrayList<>();

  public List<NestedLines> getNestedLines() {
    return nestedLines;
  }

  public NestedLines getParent() {
    return parent;
  }

  public void setParent(NestedLines parent) {
    this.parent = parent;
  }
}
