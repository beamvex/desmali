package desmali;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import desmali.source.processors.Processors;
import desmali.yaml.LoadConfig;

public class Utils {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private static final ObjectMapper MAPPER = new ObjectMapper();

	public static String toString(Object obj) throws JsonProcessingException {

		MAPPER.findAndRegisterModules();

		MAPPER.setSerializationInclusion(JsonInclude.Include.NON_NULL);

		return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj);

	}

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

		Map<String, Object> typeMap = (Map<String, Object>) LoadConfig.get("TypeMappings");

		if (typeMap.containsKey(type)) {
			return (String) typeMap.get(type);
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
				LOGGER.finest(entry.toString());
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
	public static <T> List<T> loadProcessors(Class<T> clazzType, Object processorList)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		List<T> processors = new ArrayList<T>();
		if (processorList instanceof ArrayList) {
			ArrayList<Object> list = (ArrayList<Object>) processorList;
			for (Object processor : list) {
				processors.add(loadProcessor(clazzType, processor));
			}
		}
		return processors;
	}

	public static void soften(Throwable t) {
		throw new RuntimeException(t);
	}

}
