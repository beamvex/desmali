package com.beamvex.desmali.services.output;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.config.DesmaliConfig;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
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

  /*
  public Type typeOf(Named returnNamed) {
    Type returnType;
    String typeName = returnNamed.getName();
    if (returnNamed.isObject()) {
      returnType = ast.newSimpleType(ast.newName(typeName));
    } else {
      returnType = ast.newPrimitiveType(PrimitiveType.toCode(typeName));
    }
    if (returnNamed.isArray()) {
      returnType = ast.newArrayType(returnType);
    }
    if (returnNamed.isArrayOfArrays()) {
      returnType = ast.newArrayType(returnType);
    }
    return returnType;
  }
  */
}
