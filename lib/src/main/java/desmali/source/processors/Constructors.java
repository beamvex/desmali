package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ClassNameCache;

public class Constructors implements LineProcessor {

	private static Pattern CONSTRUCTOR_PATTERN = Pattern.compile("(\\.method )(.*) (constructor <init>\\(\\)V)");
	
	@Override
	public String processLine(String line) {
		
		Matcher fieldMatch = extractConstructorDatails(line);
		
		if (fieldMatch != null) {
			
			StringBuilder sb = new StringBuilder("\t");
			
			sb.append(fieldMatch.group(2))
				.append(" ")
				.append(ClassNameCache.CLASS_DETAILS.get().name)
				.append("() {");
			
			return sb.toString();
			
		}
		
		return line;
	}

	private Matcher extractConstructorDatails(String line) {
		Matcher matcher = CONSTRUCTOR_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}

}
