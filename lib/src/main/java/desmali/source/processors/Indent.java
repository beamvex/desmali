package desmali.source.processors;

public class Indent implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {

		matches[0] = String.format("    %s", matches[0]);
		return matches;
	}

}
