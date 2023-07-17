package desmali.source.processors;

import java.util.regex.Pattern;

public class ClassNames implements LineProcessor {

	@Override
	public String processLine(String line) {
		
		if (!line.trim().equalsIgnoreCase("nop")) {
			return line;
		}
		return null;
	}

}
