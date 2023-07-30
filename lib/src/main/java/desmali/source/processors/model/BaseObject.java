package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = { "parent" })
public class BaseObject {

	private final BaseObject parent;
	private final Map<String, Object> attributes = new HashMap<String, Object>();
	private final List<Annotation> annotations = new ArrayList<Annotation>();

	public BaseObject(BaseObject parent) {
		this.parent = parent;
	}

	public BaseObject getParent() {
		return parent;
	}

	public List<Annotation> getAnnotations() {
		return annotations;
	}

	public Map<String, Object> getAttributes() {
		return attributes;
	}

}
