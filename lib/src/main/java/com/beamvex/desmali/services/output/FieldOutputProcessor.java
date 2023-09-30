package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Field;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.beamvex.desmali.services.utils.Utils;
import com.helger.jcodemodel.JDefinedClass;

@Service
public class FieldOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;
  @Autowired Utils utils;

  public boolean processField(Field field, JDefinedClass clazz, SourceFile srcFile) {

    try {

      clazz.field(0, outputUtils.typeOf(field.getType()), field.getName());

    } catch (IllegalArgumentException iae) {
      LOG.error("field failed {}", utils.lineOfTokens(field.getTokenisedLines().get(0)));
      LOG.error("field failed: {} {}", field, srcFile.getFQName());
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
