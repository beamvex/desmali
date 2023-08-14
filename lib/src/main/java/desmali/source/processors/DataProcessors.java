package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

import desmali.Utils;

public class DataProcessors {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final DataProcessor[] dataProcessors;

	public DataProcessors(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {

		List<Object> dataProcessors = (List<Object>) map.get("DataProcessors");

		List<DataProcessor> processorList = new ArrayList<DataProcessor>();

		if (dataProcessors != null) {
			for (Object processor : dataProcessors) {
				LOGGER.finest(processor.toString());
				processorList.add(Utils.loadProcessor(DataProcessor.class, processor));
			}
		}

		this.dataProcessors = processorList.toArray(new DataProcessor[] {});
	}

	public DataProcessor[] getDataProcessors() {
		return dataProcessors;
	}

}
