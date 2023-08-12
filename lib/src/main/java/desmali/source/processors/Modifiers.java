package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.logging.Logger;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;

public class Modifiers implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;
		String modifiers = (String) atype.getAttributes().getOrDefault("modifiers", "");

		if (modifiers.contains("declared-")) {
			modifiers = modifiers.replace("declared-", "");

			atype.putAttribute("modifiers", modifiers, false);
		}
		return true;
	}

}
