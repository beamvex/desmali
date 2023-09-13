package com.beamvex.desmali.services;

import java.io.File;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

@Service(value = "Smali Source Processor")
@Order(value = 1000)
public class SmaliSourceProcessor implements FileProcessor {

  @Override
  public boolean processFile(File baseDir, File current) {
    // TODO Auto-generated method stub
    return false;
  }
}
