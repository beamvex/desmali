package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import desmali.source.yaml.LoadProcessor;

public class Processors {
	
	public static final ThreadLocal<Processors> INSTANCE = new ThreadLocal<Processors>();

	private final Processor[] processors;
	
	public Processors(Processor[] processors) {
		this.processors = processors;
	}
	
	public Processors(ArrayList<Object> processors) throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		
		LoadProcessor loader = new LoadProcessor();
		List<Processor> processorList = new ArrayList<Processor>();
		
		for (Object processor: processors) {
			System.out.println(processor);
			processorList.add(loader.loadProcessor(processor));
		}
		
		this.processors = processorList.toArray(new Processor[] {});
	}
	
	public String process(String input) {
		String result = input;
		for (Processor proc : processors) {
			result = proc.process(result);
			
		}
		return result;
	}
	
}
