package com.beamvex.desmali.services.utils;

import java.lang.invoke.MethodHandles;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.CompilerTypes;
import com.beamvex.desmali.model.Named;
import com.beamvex.desmali.model.SourceFile;

@Service
public class NamedProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  public Named parseName(String typeString, SourceFile srcFile) {
    Named result = new Named();

    LOG.debug("parsing {}", typeString);

    String tmpTypeString = typeString;

    if (tmpTypeString.startsWith("[")) {
      result.setArray(true);
      tmpTypeString = tmpTypeString.substring(1);
    }

    if (tmpTypeString.startsWith("[")) {
      result.setArrayOfArrays(true);
      tmpTypeString = tmpTypeString.substring(1);
    }

    if (tmpTypeString.length() == 1) {
      CompilerTypes compilerType = CompilerTypes.valueOf(tmpTypeString);
      if (compilerType != null) {
        result.setFQName(compilerType.getName());
        result.setCompilerType(compilerType);
      } else {
        LOG.error("not found {}", tmpTypeString);
      }
    } else {
      result.setObject(true);
      result.setFQName(tmpTypeString.substring(1, tmpTypeString.length() - 1).replaceAll("/", "."));
    }

    String fqclazz = result.getFQName();

    String clazz = fqclazz.substring(fqclazz.lastIndexOf(".") + 1);
    String pkg =
        fqclazz.lastIndexOf(".") > -1 ? fqclazz.substring(0, fqclazz.lastIndexOf(".")) : "";

    if (pkg.equals("java.lang")) {
      result.setJavaLang(true);
    } else {
      if (result.isObject()) {

        if (StringUtils.isEmpty(result.getFQName())) {
          LOG.error("dodgy import {}", result);
          throw new RuntimeException("dodgy import");
        }

        srcFile.getImports().add(result);
      }
    }

    result.setName(clazz);

    return result;
  }
}
