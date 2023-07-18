package desmali.source.processors;

public class PackageAndImports implements Processor {

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder sb = new StringBuilder();
		
		sb.append("package abc.xxx;").append(eol).append(eol);
		
		sb.append(input);
		
		return sb.toString();
	}

}
