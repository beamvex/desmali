package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class Compare extends DataProcessors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String variableLeft;
	private final String variableRight;

	private final String valueLeft;
	private final String valueRight;

	private final String comparison;

	public Compare(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(params);
		variableLeft = (String) params.get("variableLeft");
		variableRight = (String) params.get("variableRight");
		valueLeft = (String) params.get("valueLeft");
		valueRight = (String) params.get("valueRight");
		comparison = (String) params.get("comparison");
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;

		String left = (String) atype.getAttributes().getOrDefault(variableLeft, valueLeft);

		String right = (String) atype.getAttributes().getOrDefault(variableRight, valueRight);

		boolean isTrue = false;

		switch (comparison) {
		case "EQ":
			isTrue = StringUtils.equals(left, right);
			break;
		default:
			isTrue = false;
		}

		if (isTrue) {

			for (DataProcessor processor : getDataProcessors()) {

				if (!processor.processData(data)) {

					return false;
				}
			}
		}
		return true;
	}

}
