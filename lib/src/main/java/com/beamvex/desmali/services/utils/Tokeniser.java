package com.beamvex.desmali.services.utils;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class Tokeniser {

  public List<String> tokenise(String line) {
    List<String> tokens = Arrays.asList(split(trim(singliseSpaces(fixup(line)))));
    return tokens;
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
