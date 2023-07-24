package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ClassNameCache;

public class ClassNames implements LineProcessor {

	private static Pattern CLASSNAME_PATTERN = Pattern.compile("(.*[: ]{1})(L[A-Za-z0-9/\\$-_]+;)(.*)");
	
	@Override
	public String processLine(String line) {
		
		Matcher className;
		while ((className = extractClassRef(line)) != null) {
			StringBuilder newLine = new StringBuilder(className.group(1));
			
			newLine.append(fixClassName(className.group(2)));
			newLine.append(className.group(3));
			line = newLine.toString();
		}
		return line;
	}

	private String fixClassName(String className) {
		// TODO Auto-generated method stub
		String clazz = className.substring(1, className.length() - 1).replaceAll("/", ".");
		
		ClassNameCache.CLASSES.get().add(clazz);
		
		clazz = clazz.replace("java.lang.", "");
		return clazz;
	}

	private Matcher extractClassRef(String line) {
		Matcher matcher = CLASSNAME_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher;
		}
		return null;
	}

}
