package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class Fields implements LineProcessor {

	private static Pattern FIELD_PATTERN = Pattern.compile("(\\.field )(.*) ([^ :]*):(.*) = (.*)");
	private static Pattern FIELD_PATTERN2 = Pattern.compile("(\\.field )(.*) ([^ :]*):(.*)");
	
	@Override
	public String processLine(String line) {
		
		Matcher fieldMatch = Utils.match(line, FIELD_PATTERN);
		
		if (fieldMatch != null) {
			
			StringBuilder sb = new StringBuilder("    ");
			
			sb.append(fieldMatch.group(2)).append(" ");
			sb.append(Utils.fixIntrinsicType(fieldMatch.group(4))).append(" ");
			sb.append(fieldMatch.group(3)).append(" = ");
			sb.append(fieldMatch.group(5)).append(";");
			
			return sb.toString();
			
		} else { 
			
			fieldMatch = Utils.match(line, FIELD_PATTERN2);
		
			if (fieldMatch != null) {
				
				StringBuilder sb = new StringBuilder("    ");
				
				sb.append(fieldMatch.group(2)).append(" ");
				sb.append(Utils.fixIntrinsicType(fieldMatch.group(4))).append(" ");
				sb.append(fieldMatch.group(3)).append(";");
				
				return sb.toString();
			}
		}
		
		return line;
	}

	
}
