package com.beamvex.desmali.services.output;

import org.eclipse.jdt.core.dom.AST;
import org.eclipse.jdt.core.dom.PrimitiveType;
import org.eclipse.jdt.core.dom.Type;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.Named;

@Service
public class OutputUtils {

  private final AST ast = AST.newAST(AST.JLS3);

  public AST getAst() {
    return ast;
  }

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
}
