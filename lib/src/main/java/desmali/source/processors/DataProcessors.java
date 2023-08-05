package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import desmali.Utils;

public class DataProcessors {

	private final DataProcessor[] dataProcessors;

	public DataProcessors(LinkedHashMap<String, Object> map)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {

		List<Object> dataProcessors = (List<Object>) map.get("DataProcessors");

		List<DataProcessor> processorList = new ArrayList<DataProcessor>();

		if (dataProcessors != null) {
			for (Object processor : dataProcessors) {
				System.out.println(processor);
				processorList.add(Utils.loadProcessor(DataProcessor.class, processor));
			}
		}

		this.dataProcessors = processorList.toArray(new DataProcessor[] {});
	}

	public DataProcessor[] getDataProcessors() {
		return dataProcessors;
	}

}
