package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class RawLines extends NamedType {

  private final List<String> rawLines = new ArrayList<>();

  public List<String> getRawLines() {
    return rawLines;
  }
}
