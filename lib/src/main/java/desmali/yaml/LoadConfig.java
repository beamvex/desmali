package desmali.yaml;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;

import org.apache.commons.lang3.BooleanUtils;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.Utils;
import desmali.source.processors.Processors;

public class LoadConfig {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
	public static final ThreadLocal<Map<String, Object>> SETTINGS = new ThreadLocal<Map<String, Object>>();

	public void run() throws StreamReadException, DatabindException, IOException, ClassNotFoundException,
			InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
			NoSuchMethodException, SecurityException {

		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

		mapper.findAndRegisterModules();

		Map settings = mapper.readValue(new File("src/main/resources/settings.yaml"), Map.class);

		settings = (Map<String, Object>) loadIncludes(settings, null, mapper);

		SETTINGS.set(settings);

		Map<String, Object> processorsConfig = new LinkedHashMap<String, Object>();

		processorsConfig.put("Processors", settings.get("Processors"));

		LOGGER.finest(mapper.writeValueAsString(settings));

		Processors.INSTANCE.set(Utils.loadProcessor(Processors.class, processorsConfig));

	}

	private Object loadIncludes(Object config, Object parent, ObjectMapper mapper)
			throws StreamReadException, DatabindException, IOException {
		if (config instanceof Map) {
			Map<String, Object> mapConfig = (Map<String, Object>) config;
			Map<String, Object> newConfig = new LinkedHashMap<String, Object>();
			for (Entry<String, Object> entry : mapConfig.entrySet()) {
				if (entry.getKey().equals("include")) {
					Object included = mapper.readValue(new File("src/main/resources/" + entry.getValue()),
							Object.class);

					included = loadIncludes(included, null, mapper);

					if (included instanceof Map) {
						newConfig.putAll((Map<? extends String, ? extends Object>) included);
					} else if (included instanceof List) {
						if (parent instanceof List) {
							List<Object> parentList = (List<Object>) parent;
							parentList.addAll((Collection<? extends Object>) included);
							return null;
						} else {
							throw new RuntimeException("Not sure how to include");
						}
					}
				} else {
					newConfig.put(entry.getKey(), loadIncludes(entry.getValue(), config, mapper));
				}
			}
			return newConfig;
		} else if (config instanceof List) {
			List<Object> listConfig = (List<Object>) config;
			List<Object> newConfig = new ArrayList<Object>();
			for (Object entry : listConfig) {

				Object newEntry = loadIncludes(entry, newConfig, mapper);
				if (newEntry != null) {
					newConfig.add(newEntry);
				}
			}
			return newConfig;
		}
		return config;

	}

	public static Object get(String name) {
		return SETTINGS.get().get(name);
	}

	public static String getString(String name) {
		return String.valueOf(get(name));
	}

	public static boolean getBoolean(String name) {

		return BooleanUtils.isTrue((Boolean) get(name));

	}

}
