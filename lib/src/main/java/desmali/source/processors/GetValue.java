package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.cache.ProcessorCache;

public class GetValue implements MatchProcessor {

	private final String variable;
	private final Integer index;

	public GetValue(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.variable = (String) params.get("variable");
		this.index = (Integer) params.get("toIndex");
	}

	@Override
	public String[] process(String[] matches) {
		matches[index] = ProcessorCache.getString(variable);
		return matches;
	}

}
