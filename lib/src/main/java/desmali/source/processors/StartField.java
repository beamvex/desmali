package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.Field;

public class StartField implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		Clazz currentObject = (Clazz) ProcessorCache.get("CLASS_OBJECT");
		Field field = new Field(currentObject);
		currentObject.getFields().add(field);
		ProcessorCache.put("CURRENT_OBJECT", field);
		
		return matches;
	}

}
