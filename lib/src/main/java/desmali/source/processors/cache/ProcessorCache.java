package desmali.source.processors.cache;

import java.util.Set;

public class ProcessorCache {

	public static final ThreadLocal<String> CLASS_NAME = new ThreadLocal<String>();
	public static final ThreadLocal<String> EXTENDS = new ThreadLocal<String>();
	public static final ThreadLocal<String> MODIFIER = new ThreadLocal<String>();
	public static final ThreadLocal<String> FQ_CLASS_NAME = new ThreadLocal<String>();
	public static final ThreadLocal<String> PACKAGE_NAME = new ThreadLocal<String>();
		
	public static final ThreadLocal<Set<String>> CLASSES = new ThreadLocal<Set<String>>();
	
	public static final ThreadLocal<Boolean> IN_METHOD = new ThreadLocal<Boolean>();
	
	public static final ThreadLocal<Boolean> LAST_LINE_BLANK = new ThreadLocal<Boolean>();
	
}
