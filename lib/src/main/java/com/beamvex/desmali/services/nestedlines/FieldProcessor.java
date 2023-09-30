package com.beamvex.desmali.services.nestedlines;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.AccessModifier;
import com.beamvex.desmali.model.Field;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.model.TokenisedLines;
import com.beamvex.desmali.services.utils.ExceptionSoftner;
import com.beamvex.desmali.services.utils.NamedProcessor;
import com.beamvex.desmali.services.utils.Utils;

@Service
@Order(value = 900)
public class FieldProcessor implements NestedLinesProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired ExceptionSoftner exceptionSoftner;

  @Autowired private NamedProcessor namedProcessor;

  @Autowired private Utils utils;

  @Override
  public boolean processNestedLines(SourceFile srcFile, TokenisedLines nestedLines) {
    if (nestedLines instanceof Field) {

      Field field = (Field) nestedLines;
      LOG.debug("{}", field.getTokenisedLines().get(0));

      try {
        boolean first = true;
        boolean fieldName = true;
        boolean type = false;
        boolean value = false;
        LOG.debug("Field tokens {}", field.getTokenisedLines().get(0));
        for (String token : field.getTokenisedLines().get(0)) {
          if (first) {
            first = false;
          } else {
            AccessModifier access = AccessModifier.of(token);
            if (access != null) {
              field.setAccessModifier(access);
            } else if ("static".equals(token)) {
              field.setStaticModifier(true);
            } else if ("final".equals(token)) {
              field.setFinalModifier(true);
            } else if ("enum".equals(token)) {
              field.setEnumModifier(true);
            } else if ("synthetic".equals(token)) {
              field.setSyntheticModifier(true);
            } else if ("volatile".equals(token)) {
              field.setVolatileModifier(true);
            } else if ("transient".equals(token)) {
              field.setTransientModifier(true);
            } else if (fieldName) {
              field.setName(token);
              fieldName = false;
            } else if (":".equals(token)) {
              type = true;
            } else if (type) {
              LOG.debug("procesing field type {}", token);
              field.setType(namedProcessor.parseName(token, srcFile));
              type = false;
            } else if ("=".equals(token)) {
              value = true;

            } else if (value) {
              field.setValue(token);
            }
          }
        }

        LOG.debug("procesed field {} {} {}", srcFile.getFQName(), field.getName(), field.getType());

      } catch (Throwable t) {
        LOG.error("Field failed: {}", utils.lineOfTokens(field.getTokenisedLines().get(0)));
        LOG.error("field failed: {} {}", field, srcFile);
        exceptionSoftner.soften(t);
      }
    }

    return true;
  }
}
