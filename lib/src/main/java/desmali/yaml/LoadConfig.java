package desmali.yaml;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.BooleanUtils;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.Utils;
import desmali.source.processors.Processors;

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

		loadIncludes(processorsConfig);

		// System.out.println(mapper.writeValueAsString(processorsConfig));

		// Processors.INSTANCE.set(Utils.loadProcessor(Processors.class,
		// processorsConfig));

	}

	private void loadIncludes(Object config) {
		if (config instanceof Map) {
			Map<String, Object> mapConfig = (Map<String, Object>) config;
			for (Entry<String, Object> entry : mapConfig.entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue().getClass());
				loadIncludes(entry.getValue());
			}
		}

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
