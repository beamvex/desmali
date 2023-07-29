package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNames implements MatchProcessor {

	private String fixClassName(String className) {
		String clazz = className.substring(1, className.length() - 1).replaceAll("/", ".");
		
		String packageName = clazz.substring(0, clazz.lastIndexOf('.'));
		String clazzName = clazz.substring(clazz.lastIndexOf('.') + 1);

		if (!packageName.equals("java.lang")) {
			ProcessorCache.CLASSES.get().add(clazz);
		}
		
		return clazzName;
	}

	@Override
	public String[] process(String[] matches) {
		matches[2] = fixClassName(matches[2]);
		return matches;
	}

}
