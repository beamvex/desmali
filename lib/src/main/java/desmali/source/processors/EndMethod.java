package desmali.source.processors;

public class EndMethod implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().equalsIgnoreCase(".end method")) {
			return "\t}";
		}
		return line;
	}

}
