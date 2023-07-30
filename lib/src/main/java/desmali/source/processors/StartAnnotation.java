package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Annotation;
import desmali.source.processors.model.BaseObject;

public class StartAnnotation implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		BaseObject currentObject = (BaseObject) ProcessorCache.get("CURRENT_OBJECT");
		Annotation annotation = new Annotation(currentObject);
		currentObject.getAnnotations().add(annotation);
		ProcessorCache.put("CURRENT_OBJECT", annotation);
		
		return matches;
	}

}
