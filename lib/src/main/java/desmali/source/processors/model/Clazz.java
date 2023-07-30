package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

public class Clazz extends LinesObject {
	
	private List<Field> fields;
	private List<Method> methods;

	public Clazz() {
		super(null);
	}

	public List<Field> getFields() {
		return fields;
	}

	public List<Method> getMethods() {
		return methods;
	}
	
	public void addField(Field field) {
		if (fields == null) {
			fields =  new ArrayList<Field>();
		}
		fields.add(field);
	}
	
	public void addMethod(Method method) {
		if (methods == null) {
			methods =  new ArrayList<Method>();
		}
		methods.add(method);
	}

}
