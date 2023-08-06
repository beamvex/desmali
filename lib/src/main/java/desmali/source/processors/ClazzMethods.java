package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.Method;

public class ClazzMethods extends DataProcessors implements DataProcessor {

	public ClazzMethods(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(map);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean processData(BaseObject data) {

		Clazz clazz = (Clazz) data;

		if (clazz.getMethods() != null) {
			for (Method m : clazz.getMethods()) {
				for (DataProcessor processor : getDataProcessors()) {
					if (!processor.processData(m)) {
						break;
					}
				}
			}
		}

		return true;
	}

}
