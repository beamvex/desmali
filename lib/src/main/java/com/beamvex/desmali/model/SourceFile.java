package com.beamvex.desmali.model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SourceFile {

  private File baseDir;
  private File sourceFile;
  private String relativePath;
  private final List<String> rawLines = new ArrayList<>();
  private final List<List<String>> tokenisedLines = new ArrayList<>();
  private String clazzName;

  public File getBaseDir() {
    return baseDir;
  }

  public List<String> getRawLines() {
    return rawLines;
  }

  public void setBaseDir(File baseDir) {
    this.baseDir = baseDir;
  }

  public File getSourceFile() {
    return sourceFile;
  }

  public List<List<String>> getTokenisedLines() {
    return tokenisedLines;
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

  public String getClazzName() {
    return clazzName;
  }

  public void setClazzName(String clazzName) {
    this.clazzName = clazzName;
  }
}
