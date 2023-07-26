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
