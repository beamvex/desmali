package desmali.callback;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.logging.Logger;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.Processors;
import desmali.yaml.LoadConfig;

//There are multiple methods to override in SimpleFileVisitor
//We override only the visitFile method.
public class MyFileVisitor extends SimpleFileVisitor<Path> {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private String search;

	public MyFileVisitor(String s) {
		search = s;
	}

	private boolean isIncluded(String fileName) {
		if (LoadConfig.get("IncludedClasses") == null) {
			return true;
		} else {
			for (String inc : (ArrayList<String>) LoadConfig.get("IncludedClasses")) {
				if (inc == null || fileName.contains(inc)) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {

		File outdir = new File(LoadConfig.getString("OutDir"));

		if (file.toString().contains(search) || StringUtils.isEmpty(search)) {
			String filename = file.toString();
			filename = filename.substring(filename.indexOf(search));
			filename = filename.substring(filename.indexOf(File.separator) + 1);
			filename = filename.replaceAll(LoadConfig.getString("InFileExt"), LoadConfig.getString("OutFileExt"));

			String className = filename.replace(File.separator, ".").replace(".java", "");

			if (isIncluded(className)) {
				LOGGER.info(filename);

				String input = FileUtils.readFileToString(file.toFile(), StandardCharsets.UTF_8);

				String result = Processors.INSTANCE.get().process(className, input);

				FileUtils.writeStringToFile(new File(outdir, filename), result, StandardCharsets.UTF_8, false);
			}

		}
		return FileVisitResult.CONTINUE;
	}
}
