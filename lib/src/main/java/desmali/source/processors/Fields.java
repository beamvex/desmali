package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ClassNameCache;

public class Fields implements LineProcessor {

	private static Pattern FIELD_PATTERN = Pattern.compile("(\\.field )(.*) ([^ :]*):(.*) = (.*)");
	
	@Override
	public String processLine(String line) {
		
		Matcher fieldMatch = extractFieldDatails(line);
		
		if (fieldMatch != null) {
			
			StringBuilder sb = new StringBuilder("\t");
			
			sb.append(fieldMatch.group(2)).append(" ");
			sb.append(fieldMatch.group(4)).append(" ");
			sb.append(fieldMatch.group(3)).append(" = ");
			sb.append(fieldMatch.group(5)).append(";");
			
			return sb.toString();
			
		}
		
		return line;
	}

	private Matcher extractFieldDatails(String line) {
		Matcher matcher = FIELD_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}

}
