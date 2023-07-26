package desmali.source.processors;

public class StringMatchProcessor implements MatchProcessor {
	
	private final String formatString;
	
	public StringMatchProcessor(String formatString) {
		this.formatString = formatString;
	}

	@Override
	public String[] process(final String[] matches) {
		matches[0] = String.format(formatString, (Object[]) matches);
		return matches;
	}

}
