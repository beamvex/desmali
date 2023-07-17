package desmali.source.processors;

import java.util.Scanner;

public class RemoveNOP implements Processor {

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder result = new StringBuilder();
		Scanner scanner = new Scanner(input);
		while (scanner.hasNextLine()) {
		  String line = scanner.nextLine();
		  if (!line.trim().equalsIgnoreCase("nop")) {
			  result.append(line).append(eol);
		  }
		}
		scanner.close();
		return result.toString();
	}

}
