package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class Constructors implements LineProcessor {

	private static Pattern CONSTRUCTOR_PATTERN = Pattern.compile("(\\.method )(.*) (constructor <init>\\(\\)V)");
	private static Pattern CONSTRUCTOR_PATTERN2 = Pattern.compile("(\\.method )static (constructor <clinit>\\(\\)V)");
	
	@Override
	public String processLine(String line) {
		
		Matcher fieldMatch = Utils.match(line, CONSTRUCTOR_PATTERN);
		
		if (fieldMatch != null) {
			
			ProcessorCache.IN_METHOD.get().inMethod = true;
			
			StringBuilder sb = new StringBuilder("    ");
			
			sb.append(fieldMatch.group(2))
				.append(" ")
				.append(ProcessorCache.CLASS_DETAILS.get().name)
				.append("() {");
			
			return sb.toString();
			
		} else {
			fieldMatch = Utils.match(line, CONSTRUCTOR_PATTERN2);
			
			if (fieldMatch != null) {
				
				ProcessorCache.IN_METHOD.get().inMethod = true;
				
				StringBuilder sb = new StringBuilder("    ");
				
				sb.append("static {");
					
				return sb.toString();
				
			}
		}
		
		return line;
	}

}
