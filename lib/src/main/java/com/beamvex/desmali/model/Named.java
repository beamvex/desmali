package com.beamvex.desmali.model;

import org.apache.commons.lang3.builder.ToStringBuilder;

public class Named {

  private String name;
  private String FQName;
  private boolean javaLang;
  private boolean object;
  private boolean array;
  private boolean arrayOfArrays;

  public boolean isArrayOfArrays() {
    return arrayOfArrays;
  }

  public void setArrayOfArrays(boolean arrayOfArrays) {
    this.arrayOfArrays = arrayOfArrays;
  }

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

  @Override
  public String toString() {
    return new ToStringBuilder(this)
        .append("name", name)
        .append("fqname", FQName)
        .append("javaLang", javaLang)
        .append("object", object)
        .append("array", array)
        .toString();
  }
}
