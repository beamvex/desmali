package com.beamvex.desmali.model;

import java.util.ArrayList;
import java.util.List;

public class Method extends TokenisedLines {

  private Named returnType;
  private final List<Param> parameters = new ArrayList<>();
  private boolean returnVoid;
  private boolean hasBody = true;

  public Named getReturnType() {
    return returnType;
  }

  public void setReturnType(Named returnType) {
    this.returnType = returnType;
  }

  public boolean isReturnVoid() {
    return returnVoid;
  }

  public void setReturnVoid(boolean returnVoid) {
    this.returnVoid = returnVoid;
  }

  public List<Param> getParameters() {
    return parameters;
  }

  public boolean isHasBody() {
    return hasBody;
  }

  public void setHasBody(boolean hasBody) {
    this.hasBody = hasBody;
  }
}
