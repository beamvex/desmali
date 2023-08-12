package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import org.apache.commons.lang3.BooleanUtils;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;

public class SetAttribute implements MatchProcessor, DataProcessor {

	private final String variable;
	private final Integer index;
	private final Boolean array;
	private final Boolean line;
	private final String value;
	private final boolean parent;
	private final boolean root;
	private final boolean fromParent;
	private final boolean fromRoot;
	private final String fromVariable;
	private final String toVariable;

	public SetAttribute(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.variable = (String) params.get("variable");
		this.index = (Integer) params.get("fromIndex");
		this.fromVariable = (String) params.get("fromVariable");
		this.toVariable = (String) params.get("toVariable");

		this.value = (String) params.get("value");

		this.array = BooleanUtils.isTrue((Boolean) params.get("array"));
		this.line = BooleanUtils.isTrue((Boolean) params.get("line"));
		this.parent = BooleanUtils.isTrue((Boolean) params.get("parent"));
		this.root = BooleanUtils.isTrue((Boolean) params.get("root"));
		this.fromParent = BooleanUtils.isTrue((Boolean) params.get("fromParent"));
		this.fromRoot = BooleanUtils.isTrue((Boolean) params.get("fromRoot"));
	}

	@Override
	public String[] process(String[] matches) {
		String ObjectRef = line ? "CURRENT_LINE" : "CURRENT_OBJECT";
		AttributeObject currentObject = (AttributeObject) ProcessorCache.get(ObjectRef);
		currentObject.putAttribute(variable, matches[index], array);
		return matches;
	}

	@Override
	public boolean processData(BaseObject data) {
		AttributeObject current = (AttributeObject) data;

		Object variableName = current.getAttributes().getOrDefault(toVariable, variable);
		Object saveValue = current.getAttributes().getOrDefault(fromVariable, value);
		
		if (fromParent) {
			saveValue = ((AttributeObject) current.getParent()).getAttributes().getOrDefault(fromVariable, value);
		} else if(fromRoot) {
			saveValue = ((AttributeObject) current.getRoot()).getAttributes().getOrDefault(fromVariable, value);
		}
		
		if (parent) {
			current = (AttributeObject) current.getParent();
		} else if(root) {
			current = current.getRoot();
		}
		
		current.putAttribute((String) variableName, saveValue, array);

		return true;
	}

}
