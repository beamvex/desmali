package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Annotation;
import desmali.source.processors.model.BaseObject;

public class EndBlock implements MatchProcessor {

	public EndBlock(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
	}

	@Override
	public String[] process(String[] matches) {
		BaseObject currentObject = (BaseObject) ProcessorCache.get("CURRENT_OBJECT");
		
		ProcessorCache.put("CURRENT_OBJECT", currentObject.getParent());
		
		return matches;
	}

}
