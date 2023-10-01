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
import com.helger.jcodemodel.IJExpression;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JExpr;
import com.helger.jcodemodel.JFieldVar;
import com.helger.jcodemodel.JMod;

@Service
public class FieldOutputProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired OutputUtils outputUtils;
  @Autowired Utils utils;

  public boolean processField(Field field, JDefinedClass clazz, SourceFile srcFile) {

    try {

      int mods = 0;
      switch (field.getAccessModifier()) {
        case PRIVATE:
          mods |= JMod.PRIVATE;
          break;
        case PROTECTED:
          mods |= JMod.PROTECTED;
          break;
        case PUBLIC:
          mods |= JMod.PUBLIC;
          break;
      }

      if (field.isStaticModifier()) {
        mods |= JMod.STATIC;
      }

      if (field.isNativeModifier()) {

        mods |= JMod.NATIVE;
      }

      if (field.isVolatileModifier()) {

        mods |= JMod.VOLATILE;
      }

      if (field.isTransientModifier()) {

        mods |= JMod.TRANSIENT;
      }

      if (field.getValue() != null) {
        LOG.debug("assigning {}", field.getValue());

        IJExpression lit = JExpr.lit(field.getValue());

        if (!field.getType().isObject()) {

          switch (field.getCompilerType()) {
            case C:
              throw new RuntimeException();

            default:
          }
        }

        JFieldVar jfield =
            clazz.field(mods, outputUtils.typeOf(field.getType()), field.getName(), lit);

      } else {
        JFieldVar jfield = clazz.field(mods, outputUtils.typeOf(field.getType()), field.getName());
      }

    } catch (RuntimeException iae) {
      LOG.error("field failed {}", utils.lineOfTokens(field.getTokenisedLines().get(0)));
      LOG.error("field failed: {} {}", field, srcFile.getFQName());
      exceptionSoftner.soften(iae);
    }
    return true;
  }
}
