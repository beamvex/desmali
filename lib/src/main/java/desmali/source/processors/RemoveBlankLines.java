package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class RemoveBlankLines implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().length() == 0) {
			
			if (ProcessorCache.LAST_LINE_BLANK.get()) {
				return null;
			}
			ProcessorCache.LAST_LINE_BLANK.set(true);
		} else {
			ProcessorCache.LAST_LINE_BLANK.set(false);
		}
		return line;
	}

}
