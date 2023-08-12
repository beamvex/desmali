package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import org.apache.commons.lang3.StringUtils;

import desmali.Utils;
import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;

public class TypeFixer implements DataProcessor {

	private final String typeName;

	public TypeFixer(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.typeName = (String) params.get("typeName");
	}

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;
		Clazz root = atype.getRoot();
		String type = (String) atype.getAttributes().getOrDefault(typeName, "");

		if (StringUtils.isNotEmpty(type)) {

			String fixedType = Utils.fixIntrinsicType(type);

			if (fixedType.equals(type)) {

				ClazzName name = new ClazzName(fixedType);

				if (!name.isLangType()) {
					root.putAttribute("imports", name.getFullClazzName(), true);
				}
				fixedType = name.getClazzName();

			}

			atype.putAttribute(typeName, fixedType, false);

		}

		return true;
	}

}
