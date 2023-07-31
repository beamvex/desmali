package desmali.source.processors;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class AddLine implements LineProcessor {

	public static final ThreadLocal<Set<String>> byteCodes = new ThreadLocal<Set<String>>();
	private static final Pattern BYTE_CODE = Pattern.compile("[ ]+([a-z]{1}[^ ]*) .*");

	@Override
	public String processLine(final String line) {

		Matcher match = BYTE_CODE.matcher(line);

		if (match.find()) {

			Set<String> theBC = byteCodes.get();

			if (theBC == null) {
				theBC = new HashSet<String>();
				byteCodes.set(theBC);
			}

			theBC.add(match.group(1));
		}

		LinesObject currentObject = (LinesObject) ProcessorCache.get("CURRENT_OBJECT");

		if (currentObject.getParent() == null) {
			System.out.println("ROOT CODE LINE: " + line);
			throw new RuntimeException("fudge");
		}

		CodeLine code = new CodeLine(line.trim());

		currentObject.addLine(code);

		return null;

	}

}
