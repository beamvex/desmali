package desmali.source.processors;

public class SeparateClasses implements LineProcessor {

	@Override
	public String processLine(String line) {
		
		return line.replaceAll(";L", ";, L");
	}

}
