package desmali.source.processors;

import java.util.regex.Pattern;

import desmali.Utils;

public class FlagMatcher implements LineProcessor {

	private final ThreadLocal<Boolean> flag;
	private final MatchProcessor[] processors;

	public FlagMatcher(final ThreadLocal<Boolean> flag, final MatchProcessor... processors) {
		this.flag = flag;
		this.processors = processors;
	}

	@Override
	public String processLine(final String line) {

		String[] returnLine = new String[] { line };

		if(flag.get()) {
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
