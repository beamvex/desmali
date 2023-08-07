package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.CodeLine;

public class Fail implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
	
	public Fail(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		
	}

	@Override
	public boolean processData(BaseObject data) {

		CodeLine atype = (CodeLine) data;
		Clazz root = atype.getRoot();
		
		LOGGER.log(Level.SEVERE, "Line Not Handled");
		
		throw new ProcessorException(atype.getLine());
		
	}

}
