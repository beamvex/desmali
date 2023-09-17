package com.beamvex.desmali.model;

public class Named {
  private String name;
  private String FQName;
  private boolean javaLang;
  private boolean object;
  private boolean array;

  public boolean isArray() {
    return array;
  }

  public void setArray(boolean array) {
    this.array = array;
  }

  public boolean isJavaLang() {
    return javaLang;
  }

  public void setJavaLang(boolean javaLang) {
    this.javaLang = javaLang;
  }

  public boolean isObject() {
    return object;
  }

  public void setObject(boolean object) {
    this.object = object;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getFQName() {
    return FQName;
  }

  public void setFQName(String fQName) {
    FQName = fQName;
  }
}
