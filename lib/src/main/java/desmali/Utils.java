package desmali;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {

	private static final Map<String, String> TYPE_REPL = new HashMap<String, String>() {{
		put("V", "void");
		put("I", "int");
		put("Z", "boolean");
	}};
	
	public static Matcher match(String line, Pattern pattern) {
		Matcher matcher = pattern.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}

	
	public static String fixIntrinsicType(String type) {
		
		if (TYPE_REPL.containsKey(type)) {
			return TYPE_REPL.get(type);
		}
		
		return type;
	}
	
}
