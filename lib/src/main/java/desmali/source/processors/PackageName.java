package desmali.source.processors;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;

public class PackageName implements DataProcessor {

	@Override
	public boolean processData(BaseObject data) {

		Clazz clazz = (Clazz) data;

		String fullClazzName = (String) clazz.getAttributes().get("className");

		clazz.putAttribute("packageName", "robs", false);

		return true;
	}

}
