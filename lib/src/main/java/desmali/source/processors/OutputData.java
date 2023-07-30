package desmali.source.processors;

import com.fasterxml.jackson.databind.ObjectMapper;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class OutputData implements Processor {

	@Override
	public String process(String className, String input) {

		try {

			Object classObj = ProcessorCache.get("CLASS_OBJECT");

			ObjectMapper mapper = new ObjectMapper();

			mapper.findAndRegisterModules();

			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(classObj);
		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
