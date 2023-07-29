package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;

public class RemoveBlankLines implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().length() == 0) {

			if ((Boolean) ProcessorCache.get(ProcessorCache.LAST_LINE_BLANK)) {
				return null;
			}
			ProcessorCache.put(ProcessorCache.LAST_LINE_BLANK, true);
		} else {
			ProcessorCache.put(ProcessorCache.LAST_LINE_BLANK, false);
		}
		return line;
	}

}
