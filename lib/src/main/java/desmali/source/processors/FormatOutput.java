package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.googlejavaformat.java.Formatter;

import desmali.Utils;

public class FormatOutput implements Processor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public String process(String className, String input) {

		try {

			String out = new Formatter().formatSource(input);

			return out.toString();

		} catch (com.google.googlejavaformat.java.FormatterException e) {

			LOGGER.log(Level.SEVERE, "format failed " + e.getMessage(), e);

			return input;

		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
