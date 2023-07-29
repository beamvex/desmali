package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;

import org.apache.commons.lang3.BooleanUtils;

import desmali.Utils;

public class RegEx implements LineProcessor {

	private final String ruleName;
	private final Pattern regExPattern;
	private final MatchProcessor[] processors;
	private final boolean debug;

	public RegEx(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.ruleName = (String) params.get("ruleName");
		this.debug = BooleanUtils.isTrue((Boolean) params.get("debug"));
		this.regExPattern = Pattern.compile((String) params.get("match"));
		this.processors = Utils.loadProcessors(MatchProcessor.class, params.get("matchProcess"));
	}

	@Override
	public String processLine(final String line) {

		String[] matches;
		String[] returnLine = new String[] { line };

		while ((matches = Utils.matchToArray(returnLine[0], regExPattern)) != null) {
			if (debug) {
				System.out.println("MATCHED " + ruleName);
			}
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
