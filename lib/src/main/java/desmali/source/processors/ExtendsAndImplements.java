package desmali.source.processors;

import java.util.ArrayList;
import java.util.List;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;

public class ExtendsAndImplements implements DataProcessor {

	@Override
	public boolean processData(BaseObject data) {

		Clazz clazz = (Clazz) data;

		ClazzName fullClazzName = new ClazzName((String) clazz.getAttributes().get("extends"));

		clazz.putAttribute("imports", fullClazzName.getFullClazzName(), true);

		clazz.putAttribute("extends", fullClazzName.getClazzName(), false);

		List<String> implement = (List<String>) clazz.getAttributes().get("implements");
		if (implement != null) {
			List<String> replImpl = new ArrayList<String>();
			for (String impl : implement) {
				ClazzName implClazz = new ClazzName(impl);
				replImpl.add(implClazz.getClazzName());
				clazz.putAttribute("imports", implClazz.getFullClazzName(), true);
			}
			clazz.putAttribute("implements", replImpl, false);
		}
		return true;
	}

}
