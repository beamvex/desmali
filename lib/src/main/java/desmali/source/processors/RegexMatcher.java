package desmali.source.processors;

import java.util.regex.Pattern;

import desmali.Utils;

public class RegexMatcher implements LineProcessor {

	private final Pattern regExPattern;
	private final MatchProcessor[] processors;

	public RegexMatcher(final String regex, final MatchProcessor processor) {
		this(Pattern.compile(regex), processor);
	}
	
	public RegexMatcher(final Pattern regex, final MatchProcessor processor) {
		this(regex, new MatchProcessor[] { processor });
	}

	public RegexMatcher(final String regex, final MatchProcessor[] processors) {
		this(Pattern.compile(regex), processors);
	}

	public RegexMatcher(final Pattern regex, final MatchProcessor[] processors) {
		regExPattern = regex;
		this.processors = processors;
	}

	@Override
	public String processLine(final String line) {

		String[] matches;
		String returnLine = line;

		while ((matches = Utils.matchToArray(returnLine, regExPattern)) != null) {
			for (MatchProcessor processor : processors) {
				returnLine = processor.process(matches, returnLine);
				if (returnLine == null) {
					return returnLine;
				}
			}
		}

		return returnLine;
	}

}
