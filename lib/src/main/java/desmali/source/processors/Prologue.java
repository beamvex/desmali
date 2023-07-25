package desmali.source.processors;

public class Prologue implements LineProcessor {

	@Override
	public String processLine(String line) {
		if (line.trim().startsWith(".prologue")) {
			return line.replaceAll(".prologue", "// DEBUG PROLOGUE END");
		}
		return line;
	}

}
