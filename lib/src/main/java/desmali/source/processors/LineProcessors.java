package desmali.source.processors;

import java.util.Scanner;

public class LineProcessors implements Processor {

	private static LineProcessor processors[] = new LineProcessor[] {
			new RemoveNOP(),
			new RemoveBlankLines(),
			new Locals(),
			new Prologue(),
			new Lines(),
			new Comments(),
			new SeparateClasses(),
			new ClassNames(),
			new ClassNameLine(),
			new Fields(),
			new Constructors(),
			new Methods(),
			new InMethods(),
			new EndMethod(),
			new Returns()
	};
	
	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder result = new StringBuilder();
		Scanner scanner = new Scanner(input);
		while (scanner.hasNextLine()) {
		  String line = scanner.nextLine();
		  for (LineProcessor lp : processors) {
			  line = lp.processLine(line);
			  if (line == null) {
				  break;
			  }
		  }
		  if (line != null) {
			  result.append(line).append(eol);
		  }
		}
		scanner.close();
		return result.toString();
	}

}
