package desmali.source.processors;

public class RemoveBlankLines implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().length() == 0) {
			return null;
		}
		return line;
	}

}
