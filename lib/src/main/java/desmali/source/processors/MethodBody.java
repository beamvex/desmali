package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;
import desmali.source.processors.model.Method;

public class MethodBody extends DataProcessors implements DataProcessor {

	public MethodBody(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(map);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean processData(BaseObject data) {

		LinesObject method = (LinesObject) data;

		if (method.getLines() != null) {
			for (CodeLine cl : method.getLines()) {
				for (DataProcessor processor : getDataProcessors()) {
					if (!processor.processData(cl)) {
						break;
					}
				}
			}
		}

		return true;
	}

}
