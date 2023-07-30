package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.Method;

public class StartMethod implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		Clazz currentObject = (Clazz) ProcessorCache.get("CLASS_OBJECT");
		Method method = new Method(currentObject);
		currentObject.getMethods().add(method);
		ProcessorCache.put("CURRENT_OBJECT", method);
		
		return matches;
	}

}
