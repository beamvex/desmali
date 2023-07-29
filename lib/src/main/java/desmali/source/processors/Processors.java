package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import desmali.Utils;

public class Processors {

	public static final ThreadLocal<Processors> INSTANCE = new ThreadLocal<Processors>();

	private final Processor[] processors;

	public Processors(Processor[] processors) {
		this.processors = processors;
	}

	public Processors(ArrayList<Object> processors)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {

		List<Processor> processorList = new ArrayList<Processor>();

		for (Object processor : processors) {
			System.out.println(processor);
			processorList.add(Utils.loadProcessor(Processor.class, processor));
		}

		this.processors = processorList.toArray(new Processor[] {});
	}

	public String process(String className, String input) {
		String result = input;
		for (Processor proc : processors) {
			result = proc.process(className, result);

		}
		return result;
	}

}
