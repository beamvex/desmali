package com.beamvex.desmali.model;

public enum CompilerTypes {
  V("void"),
  L("object"),
  I("int"),
  Z("boolean"),
  C("char"),
  B("byte"),
  J("long"),
  S("short"),
  F("float"),
  D("double");

  private final String name;

  CompilerTypes(String name) {
    this.name = name;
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
