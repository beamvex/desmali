package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

public class Clazz extends LinesObject {
	
	private final List<Field> fields = new ArrayList<Field>();
	private final List<Method> methods = new ArrayList<Method>();

	public Clazz() {
		super(null);
	}

	public List<Field> getFields() {
		return fields;
	}

	public List<Method> getMethods() {
		return methods;
	}

}
