package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.BaseObject;

public class ProcessClassData implements Processor {

	private final DataProcessor[] dataProcessors;

	public ProcessClassData(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {

		List<Object> dataProcessors = (List<Object>) map.get("DataProcessors");

		List<DataProcessor> processorList = new ArrayList<DataProcessor>();

		for (Object processor : dataProcessors) {
			System.out.println(processor);
			processorList.add(Utils.loadProcessor(DataProcessor.class, processor));
		}

		this.dataProcessors = processorList.toArray(new DataProcessor[] {});
	}

	@Override
	public String process(String className, String input) {

		try {

			BaseObject classObj = (BaseObject) ProcessorCache.get("CLASS_OBJECT");

			for (DataProcessor processor : dataProcessors) {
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
