package desmali;

import java.io.File;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.fs.walker.TreeWalker;
import desmali.source.processors.AddLine;
import desmali.yaml.LoadConfig;

public class Desmalier {

	public static void main(String[] args) throws Throwable {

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

		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

		mapper.findAndRegisterModules();

		mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

		FileUtils.write(new File("bytecodes.yaml"),
				mapper.writerWithDefaultPrettyPrinter().writeValueAsString(AddLine.byteCodes.get()));

	}

}
