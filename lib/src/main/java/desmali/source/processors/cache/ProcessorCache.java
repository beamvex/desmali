package desmali.source.processors.cache;

import java.util.Set;

public class ProcessorCache {

	public static final ThreadLocal<ClassDetails> CLASS_DETAILS = new ThreadLocal<ClassDetails>();
	
	public static final ThreadLocal<Set<String>> CLASSES = new ThreadLocal<Set<String>>();
	
	public static final ThreadLocal<InMethod> IN_METHOD = new ThreadLocal<InMethod>();
	
	public static final ThreadLocal<LastLineBlank> LAST_LINE_BLANK = new ThreadLocal<LastLineBlank>();
	
}
