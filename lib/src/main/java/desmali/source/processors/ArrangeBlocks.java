package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class ArrangeBlocks implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public boolean processData(BaseObject data) {

		LinesObject atype = (LinesObject) data;


		return true;
	}

}
