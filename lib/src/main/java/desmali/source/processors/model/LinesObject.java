package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

public class LinesObject extends AttributeObject {

	public LinesObject(BaseObject parent) {
		super(parent);
	}

	private List<CodeLine> lines;

	public List<CodeLine> getLines() {
		return lines;
	}

	public void addLine(CodeLine line) {
		if (lines == null) {
			lines = new ArrayList<CodeLine>();
		}
		lines.add(line);
	}

}
