package com.beamvex.desmali.services.output;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JCodeModel;
import com.helger.jcodemodel.writer.JCMWriter;

@Service
public class OutputUtils {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired DesmaliConfig config;

  private final JCodeModel codeModel = new JCodeModel();

  public JCodeModel getCodeModel() {
    return codeModel;
  }

  public boolean outputFiles() {

    File outDir = new File(config.getDestFolder());

    JCMWriter writer = new JCMWriter(codeModel);

    try {
      writer.build(outDir);
    } catch (IOException e) {
      exceptionSoftner.soften(e);
    }

    return true;
  }

  public AbstractJType typeOf(Named returnNamed) {
    AbstractJType returnType;
    String typeName = returnNamed.getFQName();

    if (returnNamed.isArray()) {
      typeName += "[]";
    }
    if (returnNamed.isArrayOfArrays()) {
      typeName += "[]";
    }

    if (returnNamed.isObject()) {
      returnType = codeModel.parseType(typeName);
      ;
    } else {
      returnType = codeModel.parseType(typeName);
    }

    return returnType;
  }
}
