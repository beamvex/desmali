package desmali;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.io.FileUtils;

import desmali.fs.walker.TreeWalker;
import desmali.source.processors.ProcessorException;
import desmali.yaml.LoadConfig;

public class Desmalier {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	/**
	 * Execute a bash command. We can handle complex bash commands including
	 * multiple executions (; | && ||), quotes, expansions ($), escapes (\), e.g.:
	 *     "cd /abc/def; mv ghi 'older ghi '$(whoami)"
	 * @param command
	 * @return true if bash got started, but your command may have failed.
	 */
	public static boolean executeBashCommand(String command) {
	    boolean success = false;
	    System.out.println("Executing BASH command:\n   " + command);
	    Runtime r = Runtime.getRuntime();
	    // Use bash -c so we can handle things like multi commands separated by ; and
	    // things like quotes, $, |, and \. My tests show that command comes as
	    // one argument to bash, so we do not need to quote it to make it one thing.
	    // Also, exec may object if it does not have an executable file as the first thing,
	    // so having bash here makes it happy provided bash is installed and in path.
	    String[] commands = {"bash", "-c", command};
	    try {
	        Process p = r.exec(commands);

	        p.waitFor();
	        BufferedReader b = new BufferedReader(new InputStreamReader(p.getInputStream()));
	        String line = "";

	        while ((line = b.readLine()) != null) {
	            System.out.println(line);
	        }

	        b.close();
	        success = true;
	    } catch (Exception e) {
	        System.err.println("Failed to execute bash with command: " + command);
	        e.printStackTrace();
	    }
	    return success;
	}
	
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
				//FileUtils.deleteDirectory(outdir);
				
				executeBashCommand("rm -rf outdir");
				
				outdir.mkdirs();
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
