package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;

public class ParamFixer implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String paramsName;

	public ParamFixer(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.paramsName = (String) params.get("paramsName");
	}

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;
		Clazz root = atype.getRoot();
		String params = (String) atype.getAttributes().getOrDefault(paramsName, "");

		LOGGER.info(params);

		return true;
	}

}
