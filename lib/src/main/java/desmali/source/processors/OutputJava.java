package desmali.source.processors;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class OutputJava implements Processor {

	@Override
	public String process(String className, String input) {

		try {

			Object classObj = ProcessorCache.get("CLASS_OBJECT");

			ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

			mapper.findAndRegisterModules();
			
			mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(classObj);
		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
