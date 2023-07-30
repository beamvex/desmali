package desmali.source.processors.model;

import java.util.ArrayList;
import java.util.List;

public class LinesObject extends BaseObject {

	public LinesObject(BaseObject parent) {
		super(parent);
	}

	private final List<CodeLine> lines = new ArrayList<CodeLine>();

	public List<CodeLine> getLines() {
		return lines;
	}

}
