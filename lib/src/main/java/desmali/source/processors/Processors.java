package desmali.source.processors;

public class Processors {

	private static Processor processors[] = new Processor[] {
			new LineProcessors()
	};
	
	public static String process(String input) {
		String result = input;
		for (Processor proc : processors) {
			result = proc.process(result);
			return result;
		}
		return input;
	}
	
}
