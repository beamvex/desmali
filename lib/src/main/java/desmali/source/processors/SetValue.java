package desmali.source.processors;

public class SetValue implements MatchProcessor {

	private final ThreadLocal<String> value;
	private final Integer index;

	public SetValue(final ThreadLocal<String> value, Integer index) {
		this.index = index;
		this.value = value;

	}
	
	@Override
	public String[] process(String[] matches) {
		value.set(matches[index]);
		return matches;
	}

}
