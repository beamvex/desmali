package com.beamvex.desmali.model;

public enum AccessModifier {
  PUBLIC("public"),
  PRIVATE("private"),
  PROTECTED("protected"),
  PACKAGE("");

  private final String name;

  AccessModifier(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public static AccessModifier of(String name) {
    for (AccessModifier modifier : AccessModifier.values()) {
      if (modifier.getName().equals(name)) {
        return modifier;
      }
    }
    return null;
  }
}
