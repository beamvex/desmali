package desmali.source.processors;

public class Returns implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().startsWith("return")) {
			if (line.contains("-void")) {
				return line.replaceAll("-void", ";");
			}
		}
		return line;
	}

}
