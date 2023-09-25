package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Block;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Method;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.beamvex.desmali.services.utils.Utils;

@Service
public class MethodBodyOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;

  @Autowired Utils utils;

  public boolean processMethod(Method method, Block block, SourceFile srcFile) {

    try {
      /*
            boolean first = true;
            for (List<String> line : method.getTokenisedLines()) {
              if (first) {
                first = false;
              } else {

                String comment = utils.lineOfTokens(line).toString();

                LineComment lineCom = outputUtils.getAst().newLineComment();

                EmptyState~
                ~



                qAment stmt = outputUtils.getAst().newEmptyStatement();


                block.statements().add(stmt);
              }
            }
      */
    } catch (IllegalArgumentException iae) {
      LOG.error("method body failed: {} {}", method, srcFile);
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
