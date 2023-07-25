package desmali.source.processors;

public class Lines implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().startsWith(".line")) {
			return line.replaceAll(".line", "// LINE");
		}
		return line;
	}

}
