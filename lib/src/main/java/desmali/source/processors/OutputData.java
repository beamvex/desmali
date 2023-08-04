package desmali.source.processors;

import java.io.File;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.yaml.LoadConfig;

public class OutputData implements Processor {

	@Override
	public String process(String className, String input) {

		try {

			File outdir = new File(LoadConfig.getString("OutDir"));
			String ext = LoadConfig.getString("OutDataExt");
			
			Object classObj = ProcessorCache.get("CLASS_OBJECT");

			ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

			mapper.findAndRegisterModules();
			
			mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

			String outData = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(classObj);
			
			FileUtils.writeStringToFile(new File(outdir, className.replace(".", File.separator) + ext), outData, StandardCharsets.UTF_8, false);
			
			return input;
		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
