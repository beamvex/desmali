package desmali;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {

	private static final Map<String, String> TYPE_REPL = new HashMap<String, String>() {/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

	{
		put("V", "void");
		put("I", "int");
		put("Z", "boolean");
	}};
	
	public static Matcher match(final String line, final Pattern pattern) {
		Matcher matcher = pattern.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}
	
	public static String[] toMatches(final Matcher matcher) {
		if (matcher != null) {
			List<String> matches = new ArrayList<String>();
		
			int groupCount = matcher.groupCount() + 1;
			for (int i = 0; i < groupCount ; i++) {
				matches.add(matcher.group(i));
			}
			
			return (String[]) matches.toArray(new String[] {});
		}
		return null;
	}

	public static String[] matchToArray(final String line, final Pattern pattern) {
		return toMatches(match(line, pattern));
	}
	
	public static String fixIntrinsicType(String type) {
		
		if (TYPE_REPL.containsKey(type)) {
			return TYPE_REPL.get(type);
		}
		
		return type;
	}
	
}
