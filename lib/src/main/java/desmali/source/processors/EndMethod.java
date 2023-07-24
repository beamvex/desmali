package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class EndMethod implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().equalsIgnoreCase(".end method")) {
			ProcessorCache.IN_METHOD.get().inMethod = false;
			return "    }";
		}
		return line;
	}

}
