package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.BaseObject;

public class SetAttribute implements MatchProcessor {

	private final String variable;
	private final Integer index;

	public SetAttribute(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.variable = (String) params.get("variable");
		this.index = (Integer) params.get("fromIndex");
	}

	@Override
	public String[] process(String[] matches) {
		BaseObject currentObject = (BaseObject) ProcessorCache.get("CURRENT_OBJECT");
		currentObject.getAttributes().put(variable, matches[index]);
		return matches;
	}

}
