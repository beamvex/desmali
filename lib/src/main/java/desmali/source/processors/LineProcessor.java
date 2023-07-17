package desmali.source.processors;

import java.util.Scanner;

public abstract class LineProcessor implements Processor {

	public abstract String processLine(String line);
	
	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder result = new StringBuilder();
		Scanner scanner = new Scanner(input);
		while (scanner.hasNextLine()) {
		  String line = scanner.nextLine();
		  line = processLine(line);
		  if (line != null) {
			  result.append(line).append(eol);
		  }
		}
		scanner.close();
		return result.toString();
	}

}
