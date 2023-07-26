package desmali.source.processors;

import desmali.Utils;

public class Fields implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {

		matches[4] = Utils.fixIntrinsicType(matches[4]);
		return matches;
	}

}
