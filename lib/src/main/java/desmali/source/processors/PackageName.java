package desmali.source.processors;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;

public class PackageName implements DataProcessor {

	@Override
	public boolean processData(BaseObject data) {

		Clazz clazz = (Clazz) data;

		ClazzName fullClazzName = new ClazzName((String) clazz.getAttributes().get("className"));

		clazz.putAttribute("className", fullClazzName.getClazzName(), false);

		clazz.putAttribute("packageName", fullClazzName.getPackageName(), false);

		clazz.putAttribute("fullClassName", fullClazzName.getFullClazzName(), false);

		return true;
	}

}
