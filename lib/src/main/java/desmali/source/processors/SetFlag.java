package desmali.source.processors;

public class SetFlag implements MatchProcessor {

	private final ThreadLocal<Boolean> flag;
	private final Boolean value;

	public SetFlag(final ThreadLocal<Boolean> flag, Boolean value) {
		this.flag = flag;
		this.value = value;

	}
	
	@Override
	public String[] process(String[] matches) {
		flag.set(value);
		return matches;
	}

}
