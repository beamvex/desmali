package desmali.source.processors;

import java.util.HashSet;

import desmali.source.processors.cache.ProcessorCache;

public class Reset implements Processor {

	@Override
	public String process(String input) {
		
		ProcessorCache.CLASSES.set(new HashSet<String>());
		ProcessorCache.PACKAGE_NAME.remove();
		ProcessorCache.EXTENDS.remove();
		ProcessorCache.MODIFIER.remove();
		ProcessorCache.CLASS_NAME.remove();
		ProcessorCache.FQ_CLASS_NAME.remove();
		ProcessorCache.IN_METHOD.set(false);
		ProcessorCache.LAST_LINE_BLANK.set(false);
		
		return input;
	}

}
