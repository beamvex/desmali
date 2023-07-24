package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.Utils;
import desmali.source.processors.cache.ClassNameCache;

public class Methods implements LineProcessor {

	private static Pattern METHOD_PATTERN = Pattern.compile("(\\.method )(.*) ([^ \\(]*)\\((.*)\\)(.*)");
	
	@Override
	public String processLine(String line) {
		
		Matcher fieldMatch = Utils.match(line, METHOD_PATTERN);
		
		if (fieldMatch != null) {
			
			StringBuilder sb = new StringBuilder("\t");
			
			sb.append(fieldMatch.group(2)).append(" ");
			sb.append(fieldMatch.group(5)).append(" ");
			sb.append(fieldMatch.group(3)).append("(");
			sb.append(fieldMatch.group(4)).append(") {");
			
			return sb.toString();
			
		}
		
		return line;
	}

	
}
