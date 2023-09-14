package com.beamvex.desmali.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties
@Component
public class DesmaliConfig {

  private String[] srcFolder;

  private String[] filter;

  public String[] getSrcFolder() {
    return srcFolder;
  }

  public void setSrcFolder(String[] srcFolder) {
    this.srcFolder = srcFolder;
  }

  public String[] getFilter() {
    return filter;
  }

  public void setFilter(String[] filter) {
    this.filter = filter;
  }
}
