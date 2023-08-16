package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;

public class Constructors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;
		Clazz root = atype.getRoot();
		String modifiers = (String) atype.getAttributes().getOrDefault("modifiers", "");
		String name = (String) atype.getAttributes().getOrDefault("name", "");

		if (modifiers.contains("constructor")) {
			modifiers = modifiers.replace("constructor", "");

			atype.putAttribute("isConstructor", "true", false);

			atype.putAttribute("modifiers", modifiers, false);
			atype.getAttributes().put("type", "");

			if (StringUtils.equals(name, "<init>")) {

				String className = (String) root.getAttributes().get("className");

				atype.putAttribute("name", className, false);

			}
		}

		if (StringUtils.equals(name, "<clinit>")) {
			atype.putAttribute("name", "", false);
			atype.putAttribute("initer", "initer", false);

		}

		return true;
	}

}
