package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Clazz;

public class Reset implements Processor {

	@Override
	public String process(String className, String input) {

		ProcessorCache.reset();

		ProcessorCache.put("CURRENT_OBJECT", new Clazz());
		ProcessorCache.put("CLASS_OBJECT", ProcessorCache.get("CURRENT_OBJECT"));

		return input;
	}

}
