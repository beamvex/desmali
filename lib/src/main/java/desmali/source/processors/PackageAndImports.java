package desmali.source.processors;

import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.cache.ProcessorCache;

public class PackageAndImports implements Processor {

	@Override
	public String process(String className, String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder sb = new StringBuilder();

		String packageName = className.substring(0, className.lastIndexOf("."));
		String clazz = className.substring(className.lastIndexOf(".") + 1);

		sb.append("package ").append(packageName).append(";").append(eol).append(eol);

		for (String name : (Set<String>) ProcessorCache.get(ProcessorCache.CLASSES)) {
			if (!name.startsWith("java.lang.") && !StringUtils.equals(name, className)) {
				sb.append("import ").append(name).append(";").append(eol);
			}
		}

		sb.append(eol);

		sb.append(ProcessorCache.get(ProcessorCache.MODIFIER)).append(" class ").append(clazz);

		if (!StringUtils.isEmpty((CharSequence) ProcessorCache.get(ProcessorCache.EXTENDS))) {
			sb.append(" extends ").append(ProcessorCache.get(ProcessorCache.EXTENDS));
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
