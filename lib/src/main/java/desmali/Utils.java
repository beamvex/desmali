package desmali;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {

	public static Matcher match(String line, Pattern pattern) {
		Matcher matcher = pattern.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}

	
}
