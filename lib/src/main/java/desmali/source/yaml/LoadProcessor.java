package desmali.source.yaml;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map.Entry;

import desmali.source.processors.Processor;
import desmali.source.processors.Processors;

public class LoadProcessor {

	public Processor loadProcessor(Object processor) throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		if (processor instanceof HashMap) {
			HashMap<String, Object> map = (HashMap<String, Object>) processor;
			for (Entry<String, Object> entry: map.entrySet()) {
				System.out.println(entry);
				Class<?> clazz = Class.forName(Processors.class.getPackageName() + "." + entry.getKey());
				if (entry.getValue() != null) {
					return (Processor) clazz.getConstructor(entry.getValue().getClass()).newInstance(entry.getValue());
				}
				return (Processor) clazz.getConstructor().newInstance();
			}
		}
		return null;
	}

}
