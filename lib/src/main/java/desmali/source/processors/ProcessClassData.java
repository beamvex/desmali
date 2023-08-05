package desmali.source.processors;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class ProcessClassData implements Processor {

	@Override
	public String process(String className, String input) {

		try {

			Object classObj = ProcessorCache.get("CLASS_OBJECT");

			return input;
		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
