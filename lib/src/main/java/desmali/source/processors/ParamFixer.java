package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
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

			int pi = 1;
			Map<String, String> outParamMap = new HashMap<String, String>();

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

						outParamMap.put("p" + pi, name.getClazzName());
						pi++;

						currentParam = null;
						isArray = false;
					}
				} else if (c == ';') {

					ClazzName name = new ClazzName(currentParam);

					if (!name.isLangType()) {
						root.putAttribute("imports", name.getFullClazzName(), true);
					}

					outParamMap.put("p" + pi, name.getClazzName());
					pi++;

					currentParam = null;
					isArray = false;
				} else {
					currentParam += c;
				}
			}
			atype.putAttribute(outParams, outParamMap, false);
		}

		return true;
	}

}
