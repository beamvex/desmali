package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Modifier;
import org.eclipse.jdt.core.dom.FieldDeclaration;
import org.eclipse.jdt.core.dom.Type;
import org.eclipse.jdt.core.dom.TypeDeclaration;
import org.eclipse.jdt.core.dom.VariableDeclarationFragment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.beamvex.desmali.model.Field;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.ExceptionSoftner;

@Service
public class FieldOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;

  public boolean processField(Field field, TypeDeclaration td, SourceFile srcFile) {

    try {

      VariableDeclarationFragment varDec = outputUtils.getAst().newVariableDeclarationFragment();

      FieldDeclaration fd =
          outputUtils
              .getAst()
              .newFieldDeclaration(varDec = outputUtils.getAst().newVariableDeclarationFragment());

      switch (field.getAccessModifier()) {
        case PRIVATE:
          fd.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PRIVATE));
          break;
        case PROTECTED:
          fd.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PROTECTED));
          break;
        case PUBLIC:
          fd.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.PUBLIC));
          break;
      }

      if (field.isStaticModifier()) {

        fd.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.STATIC));
        LOG.trace(" adding modifier {}", fd.modifiers());
      }

      if (field.isNativeModifier()) {

        fd.modifiers().addAll(outputUtils.getAst().newModifiers(Modifier.NATIVE));
        LOG.trace(" adding modifier {}", fd.modifiers());
      }

      if (StringUtils.isEmpty(field.getName())) {

      } else {
        varDec.setName(outputUtils.getAst().newSimpleName(field.getName()));
      }

      LOG.debug("type of {} {}", field.getName());
      Named typeNamed = field.getType();

      Type fieldType = outputUtils.typeOf(typeNamed);

      fd.setType(fieldType);

      td.bodyDeclarations().add(fd);

    } catch (IllegalArgumentException iae) {
      LOG.error("field failed: {} {}", field, srcFile);
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
