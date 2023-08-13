package desmali.source.processors;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class Locals implements DataProcessor {

	@Override
	public boolean processData(BaseObject data) {

		CodeLine line = (CodeLine) data;

		Integer locals = Integer.parseInt((String) line.getAttributes().get("locals"));

		StringBuilder sb = new StringBuilder();

		sb.append("Object result;").append("\r");
		sb.append("Exception exception;").append("\r");

		for (int i = 0; i < locals; i++) {
			sb.append("Object v").append(i).append(";\r");
		}

		line.setOutput(sb.toString());

		return true;

	}

}
