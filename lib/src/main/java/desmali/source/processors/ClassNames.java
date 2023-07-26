package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNames implements MatchProcessor {

	private String fixClassName(String className) {
		String clazz = className.substring(1, className.length() - 1).replaceAll("/", ".");
		
		ProcessorCache.CLASSES.get().add(clazz);
		
		clazz = clazz.replace("java.lang.", "");
		return clazz;
	}

	@Override
	public String[] process(String[] matches) {
		matches[2] = fixClassName(matches[2]);
		return matches;
	}

}
