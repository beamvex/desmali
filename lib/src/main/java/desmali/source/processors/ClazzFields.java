package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.Field;

public class ClazzFields extends DataProcessors implements DataProcessor {

	public ClazzFields(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(map);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean processData(BaseObject data) {

		Clazz clazz = (Clazz) data;

		if (clazz.getFields() != null) {
			for (Field f : clazz.getFields()) {
				for (DataProcessor processor : getDataProcessors()) {
					if (!processor.processData(f)) {
						break;
					}
				}
			}
		}

		return true;
	}

}
