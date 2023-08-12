package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;
import desmali.source.processors.model.CodeLine;

public class FixClassNames implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String variable;

	public FixClassNames(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		variable = (String) params.get("variable");
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;
		Clazz root = atype.getRoot();

		String clazzName = (String) atype.getAttributes().getOrDefault(variable, "");

		ClazzName name = new ClazzName(clazzName);

		if (!name.isLangType()) {
			root.putAttribute("imports", name.getFullClazzName(), true);
		}

		atype.putAttribute(variable, name.getClazzName(), false);

		return true;
	}

}
