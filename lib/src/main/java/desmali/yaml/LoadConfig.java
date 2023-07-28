package desmali.yaml;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.Utils;
import desmali.source.processors.Processors;

public class LoadConfig {

	public void run() throws StreamReadException, DatabindException, IOException, ClassNotFoundException,
			InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
			NoSuchMethodException, SecurityException {

		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

		mapper.findAndRegisterModules();

		Map<String, Object> processorsConfig = mapper.readValue(new File("src/main/resources/processors.yaml"),
				Map.class);

		System.out.println(mapper.writeValueAsString(processorsConfig));

		Processors.INSTANCE.set(Utils.loadProcessor(Processors.class, processorsConfig));

	}

}
