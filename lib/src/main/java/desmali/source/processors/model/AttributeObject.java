package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AttributeObject extends BaseObject {

	private Map<String, Object> attributes;

	public AttributeObject(BaseObject parent) {
		super(parent);
	}

	public Map<String, Object> getAttributes() {
		return attributes;
	}

	public void putAttribute(String name, Object value, Boolean array) {
		if (attributes == null) {
			attributes = new HashMap<String, Object>();
		}
		if (array) {
			List<Object> list = (List<Object>) attributes.get(name);
			if (list == null) {
				list = new ArrayList<Object>();
				attributes.put(name, list);
			}
			list.add(value);
		} else {
			attributes.put(name, value);
		}
	}

}
