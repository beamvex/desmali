package desmali.source.processors;

public class Processors {
	
	public static final ThreadLocal<Processors> INSTANCE = new ThreadLocal<Processors>();

	private final Processor[] processors;
	
	public Processors(Processor[] processors) {
		this.processors = processors;
	}
	
	public String process(String input) {
		String result = input;
		for (Processor proc : processors) {
			result = proc.process(result);
			
		}
		return result;
	}
	
}
