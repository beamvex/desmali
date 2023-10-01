package com.beamvex.desmali.services.utils;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Tokeniser {

  private static final String ___$$$STRINGTOKEN$$$___ = "___$$$STRINGTOKEN$$$___";

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private Utils utils;

  public List<String> tokenise(String line) {

    String stringValue = "";
    String lineToTokenise = line;

    int firstDoubleQuote = lineToTokenise.indexOf('"');
    if (firstDoubleQuote > -1) {
      int lastDoubleQuote = lineToTokenise.lastIndexOf('"');

      stringValue = lineToTokenise.substring(firstDoubleQuote, lastDoubleQuote + 1);

      lineToTokenise =
          line.substring(0, firstDoubleQuote - 1)
              + ___$$$STRINGTOKEN$$$___
              + line.substring(lastDoubleQuote + 1);

      LOG.debug("String token: {}", stringValue);
      LOG.debug("Line {}", lineToTokenise);
    }

    int firstSingleQuote = lineToTokenise.indexOf('\'');
    if (firstSingleQuote > -1) {
      int lastSingleQuote = lineToTokenise.lastIndexOf('\'');

      stringValue = lineToTokenise.substring(firstSingleQuote, lastSingleQuote + 1);

      lineToTokenise =
          lineToTokenise.substring(0, firstSingleQuote - 1)
              + ___$$$STRINGTOKEN$$$___
              + lineToTokenise.substring(lastSingleQuote + 1);

      LOG.debug("String token: {}", stringValue);
      LOG.debug("Line {}", lineToTokenise);
    }

    List<String> tokens = Arrays.asList(split(trim(singliseSpaces(fixup(lineToTokenise)))));
    List<String> finalTokens = new ArrayList<>();

    for (int i = 0; i < tokens.size(); i++) {
      if (tokens.get(i).equals(___$$$STRINGTOKEN$$$___)) {
        finalTokens.add(stringValue);
      } else {
        finalTokens.add(tokens.get(i));
      }
    }

    return finalTokens;
  }

  private String fixup(String line) {
    return line.replaceAll("\\{", " { ")
        .replaceAll("\\}", " } ")
        .replaceAll("\\(", " ( ")
        .replaceAll("\\)", " ) ")
        .replaceAll(",", " ")
        .replaceAll(":", " : ")
        .replaceAll("->", " -> ");
  }

  private String singliseSpaces(String line) {
    return line.replaceAll("\\s+", " ");
  }

  private String trim(String line) {
    return line.trim();
  }

  private String[] split(String line) {
    return line.split(" ");
  }
}
