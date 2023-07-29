package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class LineProcessors implements Processor {
	
	private final LineProcessor[] lineProcessors;

	public LineProcessors(ArrayList<Object> lineProcessors)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		// TODO Auto-generated constructor stub

		List<LineProcessor> processorList = new ArrayList<LineProcessor>();

		for (Object processor : lineProcessors) {
			System.out.println(processor);
			processorList.add(Utils.loadProcessor(LineProcessor.class, processor));
		}

		this.lineProcessors = processorList.toArray(new LineProcessor[] {});
	}

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder result = new StringBuilder();
		Scanner scanner = new Scanner(input);
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			for (LineProcessor lp : lineProcessors) {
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
