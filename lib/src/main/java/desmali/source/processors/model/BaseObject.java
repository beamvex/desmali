package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = { "parent" })
public class BaseObject {

	private final BaseObject parent;
	private Map<String, Object> attributes;
	private List<Annotation> annotations;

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
	
	public void putAttribute(String name, Object value) {
		if (attributes == null) {
			attributes =  new HashMap<String, Object>();
		}
		attributes.put(name, value);
	}
	
	public void addAnnotation(Annotation annotation) {
		if (annotations == null) {
			annotations =  new ArrayList<Annotation>();
		}
		annotations.add(annotation);
	}

}
