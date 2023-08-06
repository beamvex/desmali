package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.model.AttributeObject;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;

public class ParamFixer implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	private final String paramsName;
	private final String outParams;
	
	public ParamFixer(LinkedHashMap<String, Object> params)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		this.paramsName = (String) params.get("paramsName");
		this.outParams = (String) params.get("outParams");
	}

	@Override
	public boolean processData(BaseObject data) {

		AttributeObject atype = (AttributeObject) data;
		Clazz root = atype.getRoot();
		String params = (String) atype.getAttributes().getOrDefault(paramsName, "");
		
		if (StringUtils.isNotEmpty(params)) {
			LOGGER.log(Level.FINEST, "Parameters: {0}", params);

			String currentParam = null;
			boolean isArray = false;
			for (int i = 0; i < params.length(); i++) {
				char c = params.charAt(i);
				if (currentParam == null) {
					if (c == '[') {
						isArray = true;
					} else if (c == 'L') {
						currentParam = "";
					} else {
						currentParam = "" + c;
						ClazzName name = new ClazzName(currentParam);
						
						atype.putAttribute(outParams, name.getClazzName(), true);
						
						currentParam = null;
						isArray = false;
					}
				} else if (c == ';') {
					
					ClazzName name = new ClazzName(currentParam);
					
					root.putAttribute("imports", name.getFullClazzName(), true);
					atype.putAttribute(outParams, name.getClazzName(), true);
					
					currentParam = null;
					isArray = false;
				} else {
					currentParam += c;
				}
			}

		}
		
		

		return true;
	}

}
