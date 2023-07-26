package desmali.source.processors;

import java.util.Scanner;
import java.util.regex.Pattern;

public class LineProcessors implements Processor {

	private final static Pattern NOP_PATTERN = Pattern.compile("(.*)(nop)(.*)");
	private final static Pattern LOCALS_PATTERN = Pattern.compile("(.*)(\\.)(locals)(.*)");
	
	private final static LineProcessor PROCESSORS[] = new LineProcessor[] {
			new RegexMatcher(NOP_PATTERN, new NullMatchProcessor()),
			new RemoveBlankLines(),
			new RegexMatcher(LOCALS_PATTERN, new StringMatchProcessor("%2$s// %4$s %5$s")),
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
		  for (LineProcessor lp : PROCESSORS) {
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
