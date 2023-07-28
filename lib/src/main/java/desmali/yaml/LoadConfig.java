package desmali.yaml;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import desmali.source.processors.Processors;

public class LoadConfig {

	public void run() throws StreamReadException, DatabindException, IOException, ClassNotFoundException {
		
		ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
		
		mapper.findAndRegisterModules();
		
		Map<String, Object> processorsConfig = mapper.readValue(new File("src/main/resources/processors.yaml"), Map.class);
		
		System.out.println(mapper.writeValueAsString(processorsConfig));
		
		for (Entry<String, Object> entry: processorsConfig.entrySet()) {
			System.out.println(entry.getKey());
			Class<?> clazz = Class.forName(Processors.class.getPackageName() + "." + entry.getKey());
		}
		
	}
	
}
