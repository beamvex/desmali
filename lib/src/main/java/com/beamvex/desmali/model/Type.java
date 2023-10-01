package com.beamvex.desmali.model;

public class Type extends Named {
  private AccessModifier accessModifier = AccessModifier.PACKAGE;

  private boolean staticModifier;
  private boolean nativeModifier;
  private boolean finalModifier;
  private boolean enumModifier;
  private boolean syntheticModifier;
  private boolean volatileModifier;
  private boolean transientModifier;
  private boolean constructor;
  private boolean initailizer;

  public AccessModifier getAccessModifier() {
    return accessModifier;
  }

  public void setAccessModifier(AccessModifier accessModifier) {
    this.accessModifier = accessModifier;
  }

  public boolean isStaticModifier() {
    return staticModifier;
  }

  public void setStaticModifier(boolean staticModifier) {
    this.staticModifier = staticModifier;
  }

  public boolean isNativeModifier() {
    return nativeModifier;
  }

  public void setNativeModifier(boolean nativeModifier) {
    this.nativeModifier = nativeModifier;
  }

  public boolean isConstructor() {
    return constructor;
  }

  public void setConstructor(boolean constructor) {
    this.constructor = constructor;
  }

  public boolean isInitailizer() {
    return initailizer;
  }

  public void setInitailizer(boolean initailizer) {
    this.initailizer = initailizer;
  }

  public boolean isFinalModifier() {
    return finalModifier;
  }

  public void setFinalModifier(boolean finalModifier) {
    this.finalModifier = finalModifier;
  }

  public boolean isEnumModifier() {
    return enumModifier;
  }

  public void setEnumModifier(boolean enumModifier) {
    this.enumModifier = enumModifier;
  }

  public boolean isSyntheticModifier() {
    return syntheticModifier;
  }

  public void setSyntheticModifier(boolean syntheticModifier) {
    this.syntheticModifier = syntheticModifier;
  }

  public boolean isVolatileModifier() {
    return volatileModifier;
  }

  public void setVolatileModifier(boolean volatileModifier) {
    this.volatileModifier = volatileModifier;
  }

  public boolean isTransientModifier() {
    return transientModifier;
  }

  public void setTransientModifier(boolean transientModifier) {
    this.transientModifier = transientModifier;
  }
}
