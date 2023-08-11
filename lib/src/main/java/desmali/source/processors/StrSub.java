package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

import org.apache.commons.text.StringSubstitutor;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class StrSub extends DataProcessors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String formatStr;

	public StrSub(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(params);
		formatStr = (String) params.get("format");
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;

		for (DataProcessor processor : getDataProcessors()) {

			if (!processor.processData(data)) {

				return false;
			}
		}

		StringSubstitutor sub = new StringSubstitutor(atype.getAttributes());

		atype.setOutput(sub.replace(formatStr));

		return false;
	}

}
