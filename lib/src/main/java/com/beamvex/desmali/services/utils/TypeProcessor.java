package com.beamvex.desmali.services.utils;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.AccessModifier;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.model.Type;

@Service
public class TypeProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  public boolean parseType(List<String> tokens, Type type, SourceFile srcFile) {

    boolean first = true;
    for (String token : tokens) {
      if (first) {
        first = false;
      } else {
        AccessModifier access = AccessModifier.of(token);
        if (access != null) {
          type.setAccessModifier(access);
        } else if (token.equals("final")) {
          type.setFinalModifier(false);
        }
      }
    }

    return true;
  }
}
