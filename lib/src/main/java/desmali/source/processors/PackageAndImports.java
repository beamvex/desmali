package desmali.source.processors;

import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.cache.ClassNameCache;

public class PackageAndImports implements Processor {

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder sb = new StringBuilder();
		
		sb.append("package ").append(ClassNameCache.CLASS_DETAILS.get().packageName).append(";").append(eol).append(eol);
		
		for (String name : ClassNameCache.CLASSES.get()) {
			if (!name.startsWith("java.lang.") && !StringUtils.equals(name, ClassNameCache.CLASS_DETAILS.get().fqName)) {
				sb.append("import ").append(name).append(";").append(eol);
			}
		}
		
		sb.append(eol);
		
		sb.append(ClassNameCache.CLASS_DETAILS.get().modifier).append(" class ").append(ClassNameCache.CLASS_DETAILS.get().name);
		
		if (!StringUtils.isEmpty(ClassNameCache.CLASS_DETAILS.get().extendsClass)) {
			sb.append(" extends ").append(ClassNameCache.CLASS_DETAILS.get().extendsClass);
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
