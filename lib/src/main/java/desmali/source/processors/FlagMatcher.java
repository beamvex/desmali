package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class FlagMatcher implements LineProcessor {

	private final String flag;
	private final MatchProcessor[] processors;

	public FlagMatcher(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.flag = (String) params.get("flag");
		this.processors = Utils.loadProcessors(MatchProcessor.class, params.get("matchProcess"));
	}

	public FlagMatcher(final String flag, final MatchProcessor... processors) {
		this.flag = flag;
		this.processors = processors;
	}

	@Override
	public String processLine(final String line) {

		String[] returnLine = new String[] { line };

		if (ProcessorCache.getBoolean(flag)) {
			for (MatchProcessor processor : processors) {
				returnLine = processor.process(returnLine);
				if (returnLine == null) {
					return null;
				}
			}
		}

		return returnLine[0];
	}

}
