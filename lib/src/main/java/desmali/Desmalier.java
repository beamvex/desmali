package desmali;

import java.io.File;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.io.FileUtils;

import desmali.fs.walker.TreeWalker;
import desmali.source.processors.ProcessorException;
import desmali.yaml.LoadConfig;

public class Desmalier {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	public static void main(String[] args) throws Throwable {

		try {

			LOGGER.info("De-smali v0.0.1 (c) 2023");

			LoadConfig loader = new LoadConfig();

			loader.run();

			if (false)
				return;

			File outdir = new File(LoadConfig.getString("OutDir"));
			if (!outdir.exists()) {
				outdir.mkdirs();
			} else if (LoadConfig.getBoolean("CleanOutput")) {
				FileUtils.cleanDirectory(outdir);
			}

			TreeWalker.walkFileTreeAndSearch(System.getProperty("user.dir") + LoadConfig.getString("SourceDir"),
					LoadConfig.getString("Filter"));

			LOGGER.info(System.getProperty("java.util.logging.config.file"));

		} catch (ProcessorException pe) {
			LOGGER.severe(pe.getLocalizedMessage());
		} catch (Throwable t) {
			LOGGER.log(Level.SEVERE, t.getLocalizedMessage(), t);
		}
	}

}
