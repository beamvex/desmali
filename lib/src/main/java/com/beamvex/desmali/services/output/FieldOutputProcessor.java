package com.beamvex.desmali.services.output;

import java.lang.invoke.MethodHandles;
import org.apache.commons.lang3.StringEscapeUtils;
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

      IJExpression lit = null;

      if (field.getValue() != null) {

        String value = field.getValue();

        LOG.debug("assigning {}", value);

        if (!field.getType().isObject()) {

          switch (field.getType().getCompilerType()) {
            case S:
              value = value.substring(0, value.length() - 1);
              lit = JExpr.lit(Short.decode(value));
              break;
            case I:
              lit = JExpr.lit(Integer.decode(value));
              break;
            case J:
              value = value.substring(0, value.length() - 1);
              lit = JExpr.lit(Long.decode(value));
              break;
            case F:
              lit = JExpr.lit(Float.valueOf(value));
              break;
            case D:
              lit = JExpr.lit(Double.valueOf(value));
              break;
            case Z:
              lit = JExpr.lit(Boolean.valueOf(value));
              break;
            case B:
              value = value.substring(0, value.length() - 1);
              lit = JExpr.lit(Byte.decode(value));
            case C:
              LOG.info("char: {}", value);
              char charc = StringEscapeUtils.unescapeJava(utils.removeQuotes(value)).charAt(0);
              lit = JExpr.lit(charc);
              break;

            default:
              throw new RuntimeException(field.getType().getCompilerType().name());
          }
        }
      }

      if (lit != null) {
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
