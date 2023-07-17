package desmali.source.processors;

public class Comments implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().startsWith("#")) {
			return line.replaceFirst("#", "//");
		}
		return line;
	}

}
