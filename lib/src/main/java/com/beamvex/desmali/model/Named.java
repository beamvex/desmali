package com.beamvex.desmali.model;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.builder.ToStringBuilder;

public class Named extends HashMap<String, Object> {

  private String name;
  private String FQName;
  private String value;
  private boolean javaLang;
  private boolean object;
  private boolean array;
  private boolean arrayOfArrays;
  private CompilerTypes compilerType;

  public CompilerTypes getCompilerType() {
    return compilerType;
  }

  public void setCompilerType(CompilerTypes compilerType) {
    this.compilerType = compilerType;
  }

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
        .append("attrs", mapToString())
        .append("value", value)
        .toString();
  }

  private String mapToString() {
    ToStringBuilder mapStrBldr = new ToStringBuilder(this);

    for (Map.Entry<String, Object> entry : entrySet()) {
      mapStrBldr.append(entry.getKey(), entry.getValue());
    }

    return mapStrBldr.toString();
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
