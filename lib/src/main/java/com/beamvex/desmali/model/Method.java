package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class Method extends NestedLines {

  private String returnType;
  private final List<NamedType> parameters = new ArrayList<>();
  private boolean returnVoid;

  public String getReturnType() {
    return returnType;
  }

  public void setReturnType(String returnType) {
    this.returnType = returnType;
  }

  public boolean isReturnVoid() {
    return returnVoid;
  }

  public void setReturnVoid(boolean returnVoid) {
    this.returnVoid = returnVoid;
  }

  public List<NamedType> getParameters() {
    return parameters;
  }
}
