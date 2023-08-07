package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;

public class ByteCode extends DataProcessors implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final List<String> byteCodes;

	public ByteCode(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		super(params);
		byteCodes = (List<String>) params.get("byteCodes");
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;

		Object byteCode = atype.getAttributes().get("byteCode");

		if (byteCodes.contains(byteCode)) {

			for (DataProcessor processor : getDataProcessors()) {

				if (!processor.processData(data)) {

					return false;
				}
			}
		}
		return true;
	}

}
