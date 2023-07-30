package desmali;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import desmali.source.processors.MatchProcessor;
import desmali.source.processors.Processors;

public class Utils {

	private static final Map<String, String> TYPE_REPL = new HashMap<String, String>() {
		/**
		* 
		*/
		private static final long serialVersionUID = 1L;

		{
			put("V", "void");
			put("I", "int");
			put("Z", "boolean");
		}
	};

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
			for (int i = 0; i < groupCount; i++) {
				matches.add(matcher.group(i));
			}

			return matches.toArray(new String[] {});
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

	@SuppressWarnings("unchecked")
	public static <T> T loadProcessor(Class<T> clazzType, Object processor)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		if (processor instanceof HashMap) {
			HashMap<String, Object> map = (HashMap<String, Object>) processor;
			for (Entry<String, Object> entry : map.entrySet()) {
				System.out.println(entry);
				Class<?> clazz = Class.forName(Processors.class.getPackageName() + "." + entry.getKey());
				if (entry.getValue() != null) {
					try {
						return (T) clazz.getConstructor(entry.getValue().getClass()).newInstance(entry.getValue());
					} catch (NoSuchMethodException noSuchMethod) {
						// use default instead
						return (T) clazz.getConstructor().newInstance();
					}
				}
				return (T) clazz.getConstructor().newInstance();
			}
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public static MatchProcessor[] loadProcessors(Class<MatchProcessor> clazzType, Object processorList)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		List<MatchProcessor> processors = new ArrayList<MatchProcessor>();
		if (processorList instanceof ArrayList) {
			ArrayList<Object> list = (ArrayList<Object>) processorList;
			for (Object processor : list) {
				processors.add(loadProcessor(clazzType, processor));
			}
		}
		return processors.toArray(new MatchProcessor[] {});
	}

	public static void soften(Throwable t) {
		throw new RuntimeException(t);
	}

}
