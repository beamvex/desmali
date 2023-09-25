package com.beamvex.desmali.services.output;

import org.springframework.stereotype.Service;

@Service
public class OutputUtils {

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
