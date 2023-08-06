package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = { "parent", "root" })
public class BaseObject {

	private final BaseObject parent;
	private final Clazz root;
	private List<Annotation> annotations;

	public BaseObject(BaseObject parent) {
		this.parent = parent;
		BaseObject current = parent;
		while (current != null && current.getParent() != null) {
			current = current.getParent();
		}
		if (current != null) {
			root = (Clazz) current;
		} else {
			root = (Clazz) this;
		}
	}

	public Clazz getRoot() {
		return root;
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
