package desmali.source.processors;

public class GetValue implements MatchProcessor {

	private final ThreadLocal<String> value;
	private final Integer index;

	public GetValue(final ThreadLocal<String> value, Integer index) {
		this.index = index;
		this.value = value;

	}
	
	@Override
	public String[] process(String[] matches) {
		matches[index] = value.get();
		return matches;
	}

}
