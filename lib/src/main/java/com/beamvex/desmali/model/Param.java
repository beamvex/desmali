package com.beamvex.desmali.model;

public class Param {

  private String name;
  private Named type;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Named getType() {
    return type;
  }

  public void setType(Named type) {
    this.type = type;
  }
}
