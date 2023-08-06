package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.Utils;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;
import desmali.source.processors.model.Field;

public class TypeFixer implements DataProcessor {

	private final String typeName;

	public TypeFixer(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.typeName = (String) params.get("typeName");
	}

	@Override
	public boolean processData(BaseObject data) {

		Field f = (Field) data;
		Clazz root = f.getRoot();
		String type = (String) f.getAttributes().getOrDefault(typeName, "");

		String fixedType = Utils.fixIntrinsicType(type);

		if (fixedType.equals(type)) {

			ClazzName name = new ClazzName(fixedType);

			if (!name.isLangType()) {
				root.putAttribute("imports", name.getFullClazzName(), true);
			}
			fixedType = name.getClazzName();

		}

		f.putAttribute(typeName, fixedType, false);

		return true;
	}

}
