package desmali.source.processors;

import desmali.Utils;

public class FixIntrinsicTypes implements MatchProcessor {

	private final Integer matchIndex;

	public FixIntrinsicTypes(Integer index) {
		this.matchIndex = index;
	}

	public FixIntrinsicTypes(String matchIndex) {
		this.matchIndex = Integer.parseInt(matchIndex);
	}

	@Override
	public String[] process(String[] matches) {

		matches[matchIndex] = Utils.fixIntrinsicType(matches[matchIndex]);
		return matches;
	}

}
