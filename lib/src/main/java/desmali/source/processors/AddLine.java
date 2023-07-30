package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class AddLine implements LineProcessor {

	private final String ruleName;

	public AddLine(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.ruleName = (String) params.get("ruleName");

	}

	@Override
	public String processLine(final String line) {

		LinesObject currentObject = (LinesObject) ProcessorCache.get("CURRENT_OBJECT");

		CodeLine code = new CodeLine(line);

		currentObject.getLines().add(code);

		return null;

	}

}
