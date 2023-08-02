package desmali.source.processors.model;

public class CodeLine extends AttributeObject {

	private final String line;

	public CodeLine(BaseObject parent, String line) {
		super(parent);
		this.line = line;
	}

	public String getLine() {
		return line;
	}

}
