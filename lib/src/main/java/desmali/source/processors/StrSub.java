package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class StrSub extends DataProcessors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String formatStr;
	private final String variable;

	public StrSub(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(params);
		formatStr = (String) params.get("format");
		variable = (String) params.get("variable");
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;
		
		Map<String, Object> attrs = atype.getAttributes();
		attrs.put("parent", ((AttributeObject) atype.getParent()).getAttributes());
		attrs.put("root", atype.getRoot().getAttributes());
		
		for (DataProcessor processor : getDataProcessors()) {

			if (!processor.processData(data)) {

				return false;
			}
		}

		StringSubstitutor sub = new StringSubstitutor(atype.getAttributes());

		if (StringUtils.isNotEmpty(variable)) {
			atype.putAttribute(variable, sub.replace(formatStr), false);
		} else {
			atype.setOutput(sub.replace(formatStr));
		}
		return true;
	}

}
