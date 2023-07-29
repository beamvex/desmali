package desmali.source.processors;

import java.util.HashSet;
import java.util.Set;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNames implements MatchProcessor {

	private String fixClassName(String className) {
		String clazz = className.substring(1, className.length() - 1).replaceAll("/", ".");

		String packageName = clazz.substring(0, clazz.lastIndexOf('.'));
		String clazzName = clazz.substring(clazz.lastIndexOf('.') + 1);

		if (!packageName.equals("java.lang")) {
			Set<String> classes = (Set<String>) ProcessorCache.get(ProcessorCache.CLASSES);
			if (classes == null) {
				classes = new HashSet<String>();
				ProcessorCache.put(ProcessorCache.CLASSES, classes);
			}
			classes.add(clazz);
		}

		return clazzName;
	}

	@Override
	public String[] process(String[] matches) {
		matches[2] = fixClassName(matches[2]);
		return matches;
	}

}
