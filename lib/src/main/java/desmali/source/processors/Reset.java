package desmali.source.processors;

import java.util.HashSet;

import desmali.source.processors.cache.ClassDetails;
import desmali.source.processors.cache.ClassNameCache;

public class Reset implements Processor {

	@Override
	public String process(String input) {
		
		ClassNameCache.CLASSES.set(new HashSet<String>());
		ClassNameCache.CLASS_DETAILS.set(new ClassDetails());
		return input;
	}

}
