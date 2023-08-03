package desmali;

import java.io.File;

import org.apache.commons.io.FileUtils;

import desmali.fs.walker.TreeWalker;
import desmali.source.processors.ProcessorException;
import desmali.yaml.LoadConfig;

public class Desmalier {

	public static void main(String[] args) throws Throwable {

		try {
		System.out.println("De-smali v0.0.1 (c) 2023");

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
		} catch (ProcessorException pe) {
			System.out.println(pe);
		}
	}

}
