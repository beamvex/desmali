package desmali.source.processors;

public class Locals implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().startsWith(".locals")) {
			return line.replaceAll(".locals", "// locals");
		}
		return line;
	}

}
