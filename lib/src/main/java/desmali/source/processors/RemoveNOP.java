package desmali.source.processors;

public class RemoveNOP extends LineProcessor {

	@Override
	public String processLine(String line) {
		if (!line.trim().equalsIgnoreCase("nop")) {
			return line;
		}
		return null;
	}

}
