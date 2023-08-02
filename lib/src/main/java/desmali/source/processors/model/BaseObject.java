package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = { "parent" })
public class BaseObject {

	private final BaseObject parent;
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

	public void addAnnotation(Annotation annotation) {
		if (annotations == null) {
			annotations = new ArrayList<Annotation>();
		}
		annotations.add(annotation);
	}

}
