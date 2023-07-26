package desmali.source.processors;

public class StringMatchProcessor implements MatchProcessor {
	
	private final String formatString;
	
	public StringMatchProcessor(String formatString) {
		this.formatString = formatString;
	}

	@Override
	public String process(String[] matches, String returnLine) {
		return String.format(formatString, (Object[]) matches);
	}

}
