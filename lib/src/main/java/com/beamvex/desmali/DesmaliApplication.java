package com.beamvex.desmali;

import java.lang.invoke.MethodHandles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.beamvex.desmali.services.SourceDirectoryProcessor;
import com.beamvex.desmali.services.output.OutputUtils;

@SpringBootApplication
public class DesmaliApplication implements CommandLineRunner {

  @Autowired SourceDirectoryProcessor processor;

  @Autowired OutputUtils outputUtils;

  private static Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

  public static void main(String[] args) {

    SpringApplication.run(DesmaliApplication.class, args);
  }

  @Override
  public void run(String... args) {
    LOG.info("EXECUTING : command line runner");

    try {
      processor.process();

      outputUtils.outputFiles();

    } catch (Throwable t) {
      LOG.error("Oh Dear {}", t.getLocalizedMessage());
      LOG.error("Oh Dear", t);
    }
  }
}
