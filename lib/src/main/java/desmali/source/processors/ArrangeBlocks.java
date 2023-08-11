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

		try {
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

					Map<String, CodeLine> labels = new HashMap<String, CodeLine>();

					Map<String, Integer> targets = new HashMap<String, Integer>();

					for (CodeLine cl2 : atype.getLines()) {

						if (cl2.getAttributes().get("label") != null) {
							String label = (String) cl2.getAttributes().get("label");
							labels.put(label, cl2);

							cl2.setOutput(label + ":");
						}

						String byteCode = (String) cl2.getAttributes().getOrDefault("byteCode", "");

						if (byteCode.startsWith("if")) {
							LOGGER.info(Utils.toString(cl2));

							if (cl2.getAttributes().get("block") != null) {
								String label = (String) cl2.getAttributes().get("block");
								targets.put(label, targets.getOrDefault(label, 0) + 1);
							}

						} else if (byteCode.startsWith("catch")) {
							LOGGER.info(Utils.toString(cl2));

							String label = (String) cl2.getAttributes().get("catchBlock");
							targets.put(label, targets.getOrDefault(label, 0) + 1);

							String tryStart = (String) cl2.getAttributes().get("tryStart");

							labels.get(tryStart).setOutput("try {");

							String tryEnd = (String) cl2.getAttributes().get("tryEnd");

							String extype = (String) cl2.getAttributes().get("exceptionType");

							StringBuilder sbCatch = new StringBuilder();

							if (byteCode.equals("catch")) {
								sbCatch.append("catch (").append(extype).append(" e) {\n");
							} else if (byteCode.equals("catchall")) {
								sbCatch.append("finally {\n");
							}
							sbCatch.append("\t\t\tgoto ").append(label).append(";\r");
							sbCatch.append("\t\t}\n");
							labels.get(tryEnd).setOutput("}");
							cl2.setOutput(sbCatch.toString());

						} else if (byteCode.startsWith("goto")) {
							LOGGER.info(Utils.toString(cl2));

							String label = (String) cl2.getAttributes().get("target");
							targets.put(label, targets.getOrDefault(label, 0) + 1);

							cl2.setOutput("goto " + label + ";");

						}

					}

					return true;

				}

			}

		} catch (JsonProcessingException e) {
			Utils.soften(e);
		}
		return true;

	}

}
