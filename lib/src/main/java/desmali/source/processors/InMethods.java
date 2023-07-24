package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class InMethods implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (ProcessorCache.IN_METHOD.get().inMethod) {
			return "    " + line;
		}
		return line;
	}

}
