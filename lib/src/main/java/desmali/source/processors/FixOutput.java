package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.logging.Logger;

import desmali.Utils;

public class FixOutput implements Processor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public String process(String className, String input) {

		try {

			String out = input.replaceAll("// ##################################", "")
					.replaceAll("// goto ##################################", "goto ");

			return out;

		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
