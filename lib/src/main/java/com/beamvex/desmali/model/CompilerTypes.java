package com.beamvex.desmali.model;

public enum CompilerTypes {
  V("void", false, true),
  L("object", true),
  I("int"),
  Z("boolean"),
  C("char"),
  B("byte"),
  J("long"),
  S("short"),
  F("float"),
  D("double");

  private final String name;
  private final boolean voidType;
  private final boolean object;

  CompilerTypes(String name) {
    this(name, false);
  }

  CompilerTypes(String name, boolean object) {
    this(name, object, false);
  }

  public boolean isVoidType() {
    return voidType;
  }

  public boolean isObject() {
    return object;
  }

  CompilerTypes(String name, boolean object, boolean voidType) {
    this.name = name;
    this.object = object;
    this.voidType = voidType;
  }

  public String getName() {
    return name;
  }

  public static CompilerTypes of(String name) {
    for (CompilerTypes compilerType : CompilerTypes.values()) {
      if (compilerType.getName().equals(name)) {
        return compilerType;
      }
    }
    return null;
  }
}
