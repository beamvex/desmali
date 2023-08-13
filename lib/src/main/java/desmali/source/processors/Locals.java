package desmali.source.processors;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class Locals implements DataProcessor {

	@Override
	public boolean processData(BaseObject data) {

		CodeLine line = (CodeLine) data;

		StringBuilder sb = new StringBuilder();

		sb.append("Object result;").append("\r");
		sb.append("Exception exception;").append("\r");

		line.setOutput(sb.toString());

		return true;

	}

}
