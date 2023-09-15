package com.beamvex.desmali.services.utils;

import org.springframework.stereotype.Service;

@Service
public class ExceptionSoftner {

  public void soften(Throwable t) {
    throw new RuntimeException(t);
  }
}
