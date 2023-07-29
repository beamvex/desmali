package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class Reset implements Processor {

	@Override
	public String process(String className, String input) {

		ProcessorCache.reset();

		return input;
	}

}
