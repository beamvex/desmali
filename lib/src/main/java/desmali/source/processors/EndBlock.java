package desmali.source.processors;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.BaseObject;

public class EndBlock implements MatchProcessor {

	@Override
	public String[] process(String[] matches) {
		BaseObject currentObject = (BaseObject) ProcessorCache.get("CURRENT_OBJECT");
		
		if (currentObject.getParent() != null) {
			ProcessorCache.put("CURRENT_OBJECT", currentObject.getParent());
		}
		
		return matches;
	}

}
