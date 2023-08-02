package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class AddLine implements LineProcessor {

	private final List<LineProcessor> processors;

	public AddLine(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.processors = Utils.loadProcessors(LineProcessor.class, params.get("lineProcessors"));

	}

	@Override
	public String processLine(final String line) {

		LinesObject currentObject = (LinesObject) ProcessorCache.get("CURRENT_OBJECT");

		if (currentObject.getParent() == null) {
			System.out.println("ROOT CODE LINE: " + line);
			throw new RuntimeException("fudge");
		}

		CodeLine code = new CodeLine(currentObject, line.trim());

		currentObject.addLine(code);

		ProcessorCache.put("CURRENT_LINE", code);

		return null;

	}

}
