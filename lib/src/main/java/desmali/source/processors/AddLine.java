package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.Annotation;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class AddLine implements LineProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
	private final List<LineProcessor> processors;

	public AddLine(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.processors = Utils.loadProcessors(LineProcessor.class, params.get("LineProcessors"));

	}

	@Override
	public String processLine(String line) {

		line = line.trim();

		LinesObject currentObject = (LinesObject) ProcessorCache.get("CURRENT_OBJECT");

		if (currentObject instanceof Annotation) {

			currentObject.putAttribute("value", line, true);

			return null;
		}

		if (currentObject.getParent() == null) {
			LOGGER.info("ROOT CODE LINE: " + line);
			throw new ProcessorException("No lines allowed at class level");
		}

		CodeLine code = new CodeLine(currentObject, line);

		ProcessorCache.put("CURRENT_LINE", code);

		for (LineProcessor lp : processors) {
			line = lp.processLine(line);
			if (line == null) {
				break;
			}
		}

		ProcessorCache.remove("CURRENT_LINE");

		if (line != null) {

			if (code.getAttributes() == null) {
				LOGGER.info("ROOT CODE LINE: " + line);
				throw new ProcessorException("Unmatched line");
			}

			currentObject.addLine(code);
		}

		return null;

	}

}
