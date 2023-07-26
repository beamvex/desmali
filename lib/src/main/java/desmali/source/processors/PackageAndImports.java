package desmali.source.processors;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.cache.ProcessorCache;

public class PackageAndImports implements Processor {

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder sb = new StringBuilder();
		
		sb.append("package ").append(ProcessorCache.PACKAGE_NAME.get()).append(";").append(eol).append(eol);
		
		for (String name : ProcessorCache.CLASSES.get()) {
			if (!name.startsWith("java.lang.") && !StringUtils.equals(name, ProcessorCache.FQ_CLASS_NAME.get())) {
				sb.append("import ").append(name).append(";").append(eol);
			}
		}
		
		sb.append(eol);
		
		sb.append(ProcessorCache.MODIFIER.get()).append(" class ").append(ProcessorCache.CLASS_NAME.get());
		
		if (!StringUtils.isEmpty(ProcessorCache.EXTENDS.get())) {
			sb.append(" extends ").append(ProcessorCache.EXTENDS.get());
		}
		
		sb.append(" {").append(eol);
		
		sb.append(eol);
		
		sb.append(input);
		
		sb.append(eol);
		sb.append("}");
		sb.append(eol);
		
		return sb.toString();
	}

}
