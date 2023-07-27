package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNameLine implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		String fullClassName = ProcessorCache.FQ_CLASS_NAME.get();
		
		ProcessorCache.PACKAGE_NAME.set(fullClassName.substring(0, fullClassName.lastIndexOf('.')));
		ProcessorCache.CLASS_NAME.set(fullClassName.substring(fullClassName.lastIndexOf('.') + 1));
		
		return matches;
	}

}
