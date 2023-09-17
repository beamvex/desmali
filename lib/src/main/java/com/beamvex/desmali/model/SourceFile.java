package com.beamvex.desmali.model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SourceFile extends NestedLines {

  private File baseDir;
  private File sourceFile;
  private String relativePath;

  private String packageName;

  private final List<Named> imports = new ArrayList<Named>();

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
}
