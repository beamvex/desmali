package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import java.util.regex.Pattern;

import org.apache.commons.lang3.BooleanUtils;

import desmali.Utils;

public class RegEx implements LineProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String ruleName;
	private final Pattern regExPattern;
	private final List<MatchProcessor> processors;
	private final boolean debug;
	private final boolean repeat;

	public RegEx(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.ruleName = (String) params.get("ruleName");
		this.debug = BooleanUtils.isTrue((Boolean) params.get("debug"));
		this.regExPattern = Pattern.compile((String) params.get("match"));
		this.processors = Utils.loadProcessors(MatchProcessor.class, params.get("matchProcess"));
		this.repeat = BooleanUtils.isTrue((Boolean) params.get("repeat"));
	}

	@Override
	public String processLine(final String line) {

		String[] matches;
		String[] returnLine = new String[] { line };

		while ((matches = Utils.matchToArray(returnLine[0], regExPattern)) != null) {
			if (debug) {
				LOGGER.info("MATCHED " + ruleName + " " + regExPattern);
				LOGGER.info(line);
			}
			returnLine = matches;
			for (MatchProcessor processor : processors) {
				returnLine = processor.process(matches);
				if (returnLine == null) {
					return null;
				}
			}
			if (!repeat) {
				break;
			}
		}

		return returnLine[0];
	}

}
