package desmali.source.processors;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

import com.fasterxml.jackson.core.JsonProcessingException;

import desmali.Utils;
import desmali.source.processors.model.BaseObject;
import desmali.source.processors.model.Clazz;
import desmali.source.processors.model.ClazzName;
import desmali.source.processors.model.CodeLine;
import desmali.source.processors.model.LinesObject;
import desmali.source.processors.model.blocks.BlockTree;

public class ArrangeBlocks implements DataProcessor {

	private static Logger LOGGER = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

	@Override
	public boolean processData(BaseObject data) {

		try {
			LinesObject atype = (LinesObject) data;
			Clazz root = atype.getRoot();
			if (atype.getLines() == null) {
				return true;
			}

			for (CodeLine cl : atype.getLines()) {

				if (cl.getAttributes().get("label") != null) {

					StringBuilder sb = new StringBuilder();
					for (CodeLine cl2 : atype.getLines()) {
						sb.append(cl2.getLine()).append("\n");
					}

					LOGGER.finest(sb.toString());

					Map<String, CodeLine> labels = new HashMap<String, CodeLine>();

					Map<String, Integer> targets = new HashMap<String, Integer>();

					BlockTree tree = new BlockTree((String) atype.getAttributes().get("name"));

					BlockTree current = tree;

					for (CodeLine cl2 : atype.getLines()) {

						if (cl2.getAttributes().get("label") != null) {
							String label = (String) cl2.getAttributes().get("label");
							label = label.replace("_", "");
							cl2.putAttribute("label", label, false);
							labels.put(label, cl2);

							cl2.setOutput("// ##################################" + label + ":");
							BlockTree newCurrent = new BlockTree(current, label);
							current.addChild(newCurrent);
							current = newCurrent;
						} else {

							String byteCode = (String) cl2.getAttributes().getOrDefault("byteCode", "");

							if (byteCode.startsWith("if")) {
								LOGGER.finest(Utils.toString(cl2));

								if (cl2.getAttributes().get("block") != null) {
									String label = (String) cl2.getAttributes().get("block");
									label = label.replace("_", "");
									cl2.putAttribute("block", label, false);

									targets.put(label, targets.getOrDefault(label, 0) + 1);
								}

							} else if (byteCode.startsWith("catch")) {
								LOGGER.finest(Utils.toString(cl2));

								String label = (String) cl2.getAttributes().get("catchBlock");
								label = label.replace("_", "");
								cl2.putAttribute("catchBlock", label, false);

								targets.put(label, targets.getOrDefault(label, 0) + 1);

								String tryStart = (String) cl2.getAttributes().get("tryStart");

								tryStart = tryStart.replace("_", "");
								cl2.putAttribute("tryStart", tryStart, false);

								labels.get(tryStart).setOutput("try {");

								String tryEnd = (String) cl2.getAttributes().get("tryEnd");

								tryEnd = tryEnd.replace("_", "");
								cl2.putAttribute("tryEnd", tryEnd, false);

								StringBuilder sbCatch = new StringBuilder();

								if (byteCode.equals("catch")) {

									String extype = (String) cl2.getAttributes().get("exceptionType");

									ClazzName name = new ClazzName(extype);

									if (!name.isLangType()) {
										root.putAttribute("imports", name.getFullClazzName(), true);
									}
									extype = name.getClazzName();

									cl2.putAttribute("exceptionType", extype, false);

									sbCatch.append("catch (").append(extype).append(" e) {\n");
								} else if (byteCode.equals("catchall")) {
									sbCatch.append("catch (Throwable e) {\n");
								}
								sbCatch.append("exception = e;\r");
								sbCatch.append("// goto ##################################").append(label)
										.append(";\r");
								sbCatch.append("}\n");
								labels.get(tryEnd).setOutput("}");
								cl2.setOutput(sbCatch.toString());

							} else if (byteCode.startsWith("goto")) {
								LOGGER.finest(Utils.toString(cl2));

								String label = (String) cl2.getAttributes().get("target");
								label = label.replace("_", "");
								cl2.putAttribute("target", label, false);
								targets.put(label, targets.getOrDefault(label, 0) + 1);

								cl2.setOutput("// goto ##################################" + label + ";");

							} else {
								current.addLine(cl2);
							}
						}

					}

					LOGGER.fine(Utils.toString(tree));
					
					return true;

				}

			}

		} catch (JsonProcessingException e) {
			Utils.soften(e);
		}
		return true;

	}

}
