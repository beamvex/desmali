package desmali.source.processors;

public class NullMatchProcessor implements MatchProcessor {

	@Override
	public String process(String[] matches, String returnLine) {
		return null;
	}

}
