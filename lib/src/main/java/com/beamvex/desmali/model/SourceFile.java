package com.beamvex.desmali.model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SourceFile extends TokenisedLines {

  private File baseDir;
  private File sourceFile;
  private String relativePath;

  private String packageName;

  private final List<Named> imports = new ArrayList<Named>();
  private Named extendClass;
  private final List<Named> implementsClazz = new ArrayList<Named>();

  private final List<Field> fields = new ArrayList<>();
  private final List<Method> methods = new ArrayList<>();

  public List<Field> getFields() {
    return fields;
  }

  public List<Method> getMethods() {
    return methods;
  }

  public List<Named> getImports() {
    return imports;
  }

  public File getBaseDir() {
    return baseDir;
  }

  public void setBaseDir(File baseDir) {
    this.baseDir = baseDir;
  }

  public File getSourceFile() {
    return sourceFile;
  }

  public void setSourceFile(File sourceFile) {
    this.sourceFile = sourceFile;
  }

  public String getRelativePath() {
    return relativePath;
  }

  public void setRelativePath(String relativePath) {
    this.relativePath = relativePath;
  }

  public String getPackageName() {
    return packageName;
  }

  public void setPackageName(String packageName) {
    this.packageName = packageName;
  }

  public Named getExtendClass() {
    return extendClass;
  }

  public void setExtendClass(Named extendClass) {
    this.extendClass = extendClass;
  }

  public List<Named> getImplementsClazz() {
    return implementsClazz;
  }
}
