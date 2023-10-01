package com.beamvex.desmali.services.utils;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class Utils {
  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  public void print(List<String> line) {
    StringBuilder sb = lineOfTokens(line);
    LOG.debug(sb.toString());
  }

  public StringBuilder lineOfTokens(List<String> line) {
    StringBuilder sb = new StringBuilder();
    for (String part : line) {
      if (sb.length() > 0) {
        sb.append(" ");
      }
      sb.append(part);
    }
    return sb;
  }

  public String removeQuotes(String value) {

    return value.substring(1, value.length() - 1);
  }
}
