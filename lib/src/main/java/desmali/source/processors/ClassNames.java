package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ClassNameCache;

public class ClassNames implements LineProcessor {

	private static Pattern CLASSNAME_PATTERN = Pattern.compile(".*(L[A-Za-z0-9/]+;).*");
	
	@Override
	public String processLine(String line) {
		
		String className;
		while ((className = extractClassRef(line)) != null) {
			line = line.replaceFirst(className, fixClassName(className));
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

	private String extractClassRef(String line) {
		Matcher matcher = CLASSNAME_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
			return matcher.group(1);
		}
		return null;
	}

}
