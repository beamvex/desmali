package com.beamvex.desmali.services;

import java.lang.invoke.MethodHandles;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import com.beamvex.desmali.model.SourceFile;
import com.beamvex.desmali.services.utils.NamedProcessor;
import com.beamvex.desmali.services.utils.Tokeniser;
import com.beamvex.desmali.services.utils.TypeProcessor;

@Service(value = "Class Meta Source Processor")
@Order(value = 710)
public class ClassMetaSourceProcessor implements SourceFileProcessor {

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  @Autowired private Tokeniser tokeniser;
  @Autowired private TypeProcessor typeProcessor;
  @Autowired private NamedProcessor namedProcessor;

  @Override
  public boolean processFile(SourceFile srcFile) {
    LOG.debug("processing file {}", srcFile.getRelativePath());

    for (List<String> tokens : srcFile.getTokenisedLines()) {

      if (tokens.get(0).equals(".class")) {
        typeProcessor.parseType(tokens, srcFile, srcFile);
      } else if (tokens.get(0).equals(".super")) {
        srcFile.setExtendClass(namedProcessor.parseName(tokens.get(1), srcFile));
      } else if (tokens.get(0).equals(".implements")) {
        srcFile.getImplementsClazz().add(namedProcessor.parseName(tokens.get(1), srcFile));
      }
    }

    return true;
  }
}
