package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;

import desmali.Utils;

public class RegEx implements LineProcessor {

	private final Pattern regExPattern;
	private final MatchProcessor[] processors;

	public RegEx(LinkedHashMap<String, Object> params) throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		this.regExPattern = Pattern.compile((String) params.get("match"));
		this.processors = Utils.loadProcessors(MatchProcessor.class, params.get("matchProcess"));
	}

	public RegEx(final String regex, final MatchProcessor... processors) {
		this(Pattern.compile(regex), processors);
	}

	public RegEx(final Pattern regex, final MatchProcessor... processors) {
		regExPattern = regex;
		this.processors = processors;
	}

	@Override
	public String processLine(final String line) {

		String[] matches;
		String[] returnLine = new String[] { line };

		while ((matches = Utils.matchToArray(returnLine[0], regExPattern)) != null) {
			returnLine = matches;
			for (MatchProcessor processor : processors) {
				returnLine = processor.process(matches);
				if (returnLine == null) {
					return null;
				}
			}
		}

		return returnLine[0];
	}

}
