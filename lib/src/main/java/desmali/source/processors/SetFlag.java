package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.cache.ProcessorCache;

public class SetFlag implements MatchProcessor {

	private final String flag;
	private final Boolean value;

	public SetFlag(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.flag = (String) params.get("flag");
		this.value = (Boolean) params.get("value");
	}

	public SetFlag(final String flag, final Boolean value) {
		this.flag = flag;
		this.value = value;

	}

	@Override
	public String[] process(String[] matches) {
		ProcessorCache.put(flag, value);
		return matches;
	}

}
