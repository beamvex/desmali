package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

import com.fasterxml.jackson.core.JsonProcessingException;

import desmali.Utils;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;

public class ArrangeBlocks implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public boolean processData(BaseObject data) {

		LinesObject atype = (LinesObject) data;

		if (atype.getLines() == null) {
			return true;
		}

		for (CodeLine cl : atype.getLines()) {

			if (cl.getAttributes().get("label") != null) {

				StringBuilder sb = new StringBuilder();
				for (CodeLine cl2 : atype.getLines()) {
					sb.append(cl2.getLine()).append("\n");
				}

				LOGGER.info(sb.toString());

				Map<String, Integer> labels = new HashMap<String, Integer>();

				for (CodeLine cl2 : atype.getLines()) {

					if (cl2.getAttributes().get("label") != null) {
						String label = (String) cl2.getAttributes().get("label");
						labels.put(label, labels.getOrDefault(label, 0) + 1);
					}

				}

				try {
					LOGGER.info(Utils.toString(labels));
				} catch (JsonProcessingException e) {
					Utils.soften(e);
				}

				if (true) {
					throw new ProcessorException("found a method");
				} else {
					return true;
				}

			}

		}

		return true;
	}

}
