package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.cache.ClassNameCache;

public class ClassNameLine implements LineProcessor {
	
	private static Pattern CLASSNAME_PATTERN = Pattern.compile("\\.class ([A-Za-z ]+) ([A-Za-z0-9\\.]+).*");

	@Override
	public String processLine(String line) {
		if (line.startsWith(".class")) {
			extractClassDetails(line);
			return null;
		}
		if (line.startsWith(".source")) {
			return null;
		}
		return line;
	}

	private void extractClassDetails(String line) {
		// TODO Auto-generated method stub
		
		Matcher matcher = CLASSNAME_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
						
			String fullClassName = matcher.group(2);
			
			ClassNameCache.CLASS_DETAILS.get().modifier = matcher.group(1); 
			ClassNameCache.CLASS_DETAILS.get().packageName = fullClassName.substring(0, fullClassName.lastIndexOf('.'));
			ClassNameCache.CLASS_DETAILS.get().name = fullClassName.substring(fullClassName.lastIndexOf('.'));
			
		} else {
			System.out.println("nope " + line);
		}
		
	}

}
