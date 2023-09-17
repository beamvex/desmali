package com.beamvex.desmali.services.method;

import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;

@Service
public class ParameterProcessor {

  public boolean parseParameters(String params, Method method, SourceFile srcFile) {
    return true;
  }
}
