package com.beamvex.desmali.services.method;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.CompilerTypes;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.Param;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.NamedProcessor;

@Service
public class ParameterProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private NamedProcessor namedProcessor;

  public boolean parseParameters(String params, Method method, SourceFile srcFile) {

    int start = 0;
    int paramCount = 1;
    StringBuilder sb = new StringBuilder();
    while (start < params.length()) {
      String currentChar = String.valueOf(params.charAt(start));

      if (currentChar.equals("[")) {
        sb.append(currentChar);
      } else {
        CompilerTypes currentType = CompilerTypes.valueOf(currentChar);
        sb.append(currentChar);
        if (currentType.isObject()) {
          int lastIndex = params.indexOf(";", start);
          sb.append(params.subSequence(start + 1, lastIndex + 1));
          start = lastIndex;
        }

        LOG.debug("param: {}", sb);
        Named parameterType = namedProcessor.parseName(sb.toString(), srcFile);

        Param param = new Param();
        param.setType(parameterType);
        param.setName("p" + paramCount);

        method.getParameters().add(param);
        paramCount++;

        sb = new StringBuilder();
      }
      start++;
    }

    return true;
  }
}
