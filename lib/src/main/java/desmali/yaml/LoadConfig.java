package desmali.yaml;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.BooleanUtils;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public class LoadConfig {

	public static final ThreadLocal<Map<String, Object>> SETTINGS = new ThreadLocal<Map<String, Object>>();

	public void run() throws StreamReadException, DatabindException, IOException, ClassNotFoundException,
			InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
			NoSuchMethodException, SecurityException {

		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

		mapper.findAndRegisterModules();

		SETTINGS.set(mapper.readValue(new File("src/main/resources/settings.yaml"), Map.class));

		System.out.println(mapper.writeValueAsString(SETTINGS.get()));

		Map<String, Object> processorsConfig = mapper.readValue(new File("src/main/resources/processors.yaml"),
				Map.class);

		processorsConfig = (Map<String, Object>) loadIncludes(processorsConfig);

		System.out.println(mapper.writeValueAsString(processorsConfig));

		// Processors.INSTANCE.set(Utils.loadProcessor(Processors.class,
		// processorsConfig));

	}

	private Object loadIncludes(Object config) {
		return loadIncludes(config, null);

	}

	private Object loadIncludes(Object config, Object parent) {
		if (config instanceof Map) {
			Map<String, Object> mapConfig = (Map<String, Object>) config;
			Map<String, Object> newConfig = new HashMap<String, Object>();
			for (Entry<String, Object> entry : mapConfig.entrySet()) {
				if (entry.getValue() != null) {
					System.out.println(entry.getKey() + ":" + entry.getValue().getClass());
				}
				newConfig.put(entry.getKey(), loadIncludes(entry.getValue(), config));

			}
			return newConfig;
		} else if (config instanceof List) {
			List<Object> listConfig = (List<Object>) config;
			List<Object> newConfig = new ArrayList<Object>();
			for (Object entry : listConfig) {
				System.out.println(entry.getClass());
				newConfig.add(loadIncludes(entry, config));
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
