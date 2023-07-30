package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseObject {

	private final Map<String, Object> attributes = new HashMap<String, Object>();
	private final List<Annotation> annotations = new ArrayList<Annotation>();

	public List<Annotation> getAnnotations() {
		return annotations;
	}

	public Map<String, Object> getAttributes() {
		return attributes;
	}

}
