package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import org.apache.commons.lang3.BooleanUtils;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.BaseObject;

public class SetAttribute implements MatchProcessor {

	private final String variable;
	private final Integer index;
	private final Boolean array;

	public SetAttribute(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.variable = (String) params.get("variable");
		this.index = (Integer) params.get("fromIndex");
		this.array = BooleanUtils.isTrue((Boolean) params.get("array"));
	}

	@Override
	public String[] process(String[] matches) {
		BaseObject currentObject = (BaseObject) ProcessorCache.get("CURRENT_OBJECT");
		currentObject.putAttribute(variable, matches[index], array);
		return matches;
	}

}
