package com.beamvex.desmali.services.method;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.NamedProcessor;

@Service
public class ParameterProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private NamedProcessor namedProcessor;

  public boolean parseParameters(String params, Method method, SourceFile srcFile) {

    LOG.info(params);

    return true;
  }
}
