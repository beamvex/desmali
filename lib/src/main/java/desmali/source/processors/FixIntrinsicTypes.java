package desmali.source.processors;

import desmali.Utils;

public class FixIntrinsicTypes implements MatchProcessor {

	private final int matchIndex;
	
	public FixIntrinsicTypes(int matchIndex) {
		this.matchIndex = matchIndex;
	}
	
	@Override
	public String[] process(String[] matches) {

		matches[matchIndex] = Utils.fixIntrinsicType(matches[matchIndex]);
		return matches;
	}

}
