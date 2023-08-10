package desmali.source.processors.model;

public class CodeLine extends AttributeObject {

	private final String line;
	private String output;

	public CodeLine(BaseObject parent, String line) {
		super(parent);
		this.line = line;
	}

	public String getLine() {
		return line;
	}

	public String getOutput() {
		return output;
	}

	public void setOutput(String output) {
		this.output = output;
	}

}
