package desmali.source.processors.cache;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.BooleanUtils;

public class ProcessorCache {

	private static final ThreadLocal<Map<String, Object>> CACHE = new ThreadLocal<Map<String, Object>>();

	public static final String LAST_LINE_BLANK = "LAST_LINE_BLANK";
	public static final String PACKAGE_NAME = "PACKAGE_NAME";
	public static final String FQ_CLASS_NAME = "FQ_CLASS_NAME";
	public static final String CLASS_NAME = "CLASS_NAME";

	public static final String CLASSES = "CLASSES";

	public static final String MODIFIER = "MODIFIER";
	public static final String EXTENDS = "EXTENDS";

	public static Object get(String name) {
		return CACHE.get().get(name);
	}

	public static void put(String name, Object value) {
		CACHE.get().put(name, value);
	}

	public static void reset() {
		CACHE.set(new HashMap<String, Object>());
	}

	public static boolean getBoolean(String name) {

		return BooleanUtils.isTrue((Boolean) get(name));

	}

	public static String getString(String name) {
		return String.valueOf(get(name));
	}

	public static void remove(String name) {
		CACHE.get().remove(name);

	}

}
