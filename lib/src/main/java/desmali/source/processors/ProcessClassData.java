package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.BaseObject;

public class ProcessClassData extends DataProcessors implements Processor {

	public ProcessClassData(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(map);
	}

	@Override
	public String process(String className, String input) {

		try {

			BaseObject classObj = (BaseObject) ProcessorCache.get("CLASS_OBJECT");

			for (DataProcessor processor : getDataProcessors()) {
				if (!processor.processData(classObj)) {
					break;
				}
			}

			return input;
		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
