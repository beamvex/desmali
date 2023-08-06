package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;

public class MakeSet implements DataProcessor {

	private final String attribute;

	public MakeSet(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.attribute = (String) params.get("attribute");
	}

	@Override
	public boolean processData(BaseObject data) {

		Clazz root = data.getRoot();
		List<String> list = (List<String>) root.getAttributes().getOrDefault(attribute, "");

		Set<String> set = new HashSet<String>();

		set.addAll(list);

		root.putAttribute(attribute, set, false);

		return true;
	}

}
