package desmali.source.processors;

import java.util.HashSet;

import desmali.source.processors.cache.ClassDetails;
import desmali.source.processors.cache.InMethod;
import desmali.source.processors.cache.LastLineBlank;
import desmali.source.processors.cache.ProcessorCache;

public class Reset implements Processor {

	@Override
	public String process(String input) {
		
		ProcessorCache.CLASSES.set(new HashSet<String>());
		ProcessorCache.CLASS_DETAILS.set(new ClassDetails());
		ProcessorCache.IN_METHOD.set(new InMethod());
		ProcessorCache.LAST_LINE_BLANK.set(new LastLineBlank());
		
		return input;
	}

}
