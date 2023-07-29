package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNameLine implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		String fullClassName = (String) ProcessorCache.get(ProcessorCache.FQ_CLASS_NAME);

		ProcessorCache.put(ProcessorCache.PACKAGE_NAME, fullClassName.substring(0, fullClassName.lastIndexOf('.')));
		ProcessorCache.put(ProcessorCache.CLASS_NAME, fullClassName.substring(fullClassName.lastIndexOf('.') + 1));

		return matches;
	}

}
