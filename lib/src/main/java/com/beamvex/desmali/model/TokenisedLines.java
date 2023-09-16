package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class TokenisedLines extends RawLines {

  private final List<List<String>> tokenisedLines = new ArrayList<>();

  public List<List<String>> getTokenisedLines() {
    return tokenisedLines;
  }
}
