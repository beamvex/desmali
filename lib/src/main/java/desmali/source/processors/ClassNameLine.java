package desmali.source.processors;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.cache.ProcessorCache;

public class ClassNameLine implements LineProcessor {
	
	private static Pattern CLASSNAME_PATTERN = Pattern.compile("\\.class ([A-Za-z ]+) ([A-Za-z0-9\\.\\$-_]+).*");
	private static Pattern CLASSNAME_PATTERN2 = Pattern.compile("\\.class ([A-Za-z0-9\\.\\$-_]+).*");

	@Override
	public String processLine(String line) {
		if (line.startsWith(".class")) {
			extractClassDetails(line);
			return null;
		}
		if (line.startsWith(".super")) {
			extractSuper(line);
			return null;
		}
		if (line.startsWith(".source")) {
			return null;
		}
		return line;
	}

	private void extractSuper(String line) {
		// TODO Auto-generated method stub
		line = line.substring(".super ".length());
		if (!StringUtils.equals(line, "Object")) {
			ProcessorCache.CLASS_DETAILS.get().extendsClass = line;
		}
	}

	private void extractClassDetails(String line) {
		// TODO Auto-generated method stub
		
		Matcher matcher = CLASSNAME_PATTERN.matcher(line);
	    boolean matchFound = matcher.find();
		
		if (matchFound) {
						
			extractNameAndPackage(matcher.group(1), matcher.group(2));
			
		} else {			
			matcher = CLASSNAME_PATTERN2.matcher(line);
		    matchFound = matcher.find();
		    
		    if (matchFound) {
		    	extractNameAndPackage(null, matcher.group(1));
		    } else {
		    	System.out.println("Nope " + line);
		    }
		    
		}
		
	}

	private void extractNameAndPackage(String modifier, String fullClassName) {
			
		
		ProcessorCache.CLASS_DETAILS.get().modifier = modifier; 
		ProcessorCache.CLASS_DETAILS.get().packageName = fullClassName.substring(0, fullClassName.lastIndexOf('.'));
		ProcessorCache.CLASS_DETAILS.get().name = fullClassName.substring(fullClassName.lastIndexOf('.') + 1);
		ProcessorCache.CLASS_DETAILS.get().fqName = fullClassName;
	}

}
