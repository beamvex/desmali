package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import org.apache.commons.lang3.BooleanUtils;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.AttributeObject;

public class SetAttribute implements MatchProcessor {

	private final String variable;
	private final Integer index;
	private final Boolean array;
	private final Boolean line;

	public SetAttribute(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.variable = (String) params.get("variable");
		this.index = (Integer) params.get("fromIndex");
		this.array = BooleanUtils.isTrue((Boolean) params.get("array"));
		this.line = BooleanUtils.isTrue((Boolean) params.get("line"));
	}

	@Override
	public String[] process(String[] matches) {
		String ObjectRef = line ? "CURRENT_LINE" : "CURRENT_OBJECT";
		AttributeObject currentObject = (AttributeObject) ProcessorCache.get(ObjectRef);
		currentObject.putAttribute(variable, matches[index], array);
		return matches;
	}

}
