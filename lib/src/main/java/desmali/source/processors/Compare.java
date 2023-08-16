package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;

public class Compare extends DataProcessors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final boolean rootLeft;
	private final boolean rootRight;

	private final boolean parentLeft;
	private final boolean parentRight;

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

		this.parentLeft = BooleanUtils.isTrue((Boolean) params.get("parentLeft"));
		this.rootLeft = BooleanUtils.isTrue((Boolean) params.get("rootLeft"));

		this.parentRight = BooleanUtils.isTrue((Boolean) params.get("parentRight"));
		this.rootRight = BooleanUtils.isTrue((Boolean) params.get("rootRight"));

		LOGGER.log(Level.FINEST, "variableLeft = {0}", params.get("variableLeft"));
		LOGGER.log(Level.FINEST, "variableRight = {0}", params.get("variableRight"));
		LOGGER.log(Level.FINEST, "valueLeft = {0}", params.get("valueLeft"));
		LOGGER.log(Level.FINEST, "valueRight = {0}", params.get("valueRight"));
		LOGGER.log(Level.FINEST, "comparison = {0}", params.get("comparison"));

		LOGGER.log(Level.FINEST, "parentLeft = {0}", BooleanUtils.isTrue((Boolean) params.get("parentLeft")));
		LOGGER.log(Level.FINEST, "rootLeft = {0}", BooleanUtils.isTrue((Boolean) params.get("rootLeft")));

		LOGGER.log(Level.FINEST, "parentRight = {0}", BooleanUtils.isTrue((Boolean) params.get("parentRight")));
		LOGGER.log(Level.FINEST, "rootRight = {0}", BooleanUtils.isTrue((Boolean) params.get("rootRight")));

	}

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;

		AttributeObject attrLeft = atype;
		AttributeObject attrRight = atype;

		if (parentLeft) {
			attrLeft = (AttributeObject) atype.getParent();
		} else if (rootLeft) {
			attrLeft = atype.getRoot();
		}

		if (parentRight) {
			attrRight = (AttributeObject) atype.getParent();
		} else if (rootRight) {
			attrRight = atype.getRoot();
		}

		String left = (String) attrLeft.getAttributes().getOrDefault(variableLeft, valueLeft);

		String right = (String) attrRight.getAttributes().getOrDefault(variableRight, valueRight);

		boolean isTrue = false;

		LOGGER.log(Level.FINE, "{0} {1} {2}", new Object[] { variableLeft, comparison, variableRight });

		LOGGER.log(Level.FINE, "{0} {1} {2} {3} {4}",
				new Object[] { left, comparison, right, left == null, right == null });

		switch (comparison) {
		case "EQ":
			isTrue = StringUtils.equals(left, right);
			break;
		case "NE":
			isTrue = !StringUtils.equals(left, right);
			break;
		default:
			isTrue = false;
		}

		LOGGER.log(Level.FINE, "isTrue: {0}", new Object[] { isTrue });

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
