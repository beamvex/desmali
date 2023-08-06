package desmali.source.processors.model;

public class ClazzName {

	private final String clazzName;
	private final String fullClazzName;
	private final String packageName;
	private final boolean langType;

	public ClazzName(String clazzName) {

		this.fullClazzName = clazzName.replace('/', '.');

		if (fullClazzName.contains(".")) {
			this.clazzName = fullClazzName.substring(fullClazzName.lastIndexOf('.') + 1);
			this.packageName = fullClazzName.substring(0, fullClazzName.lastIndexOf('.'));

		} else {
			this.clazzName = fullClazzName;
			this.packageName = "";
		}

		this.langType = packageName.equals("java.lang");

	}

	public String getClazzName() {
		return clazzName;
	}

	public String getFullClazzName() {
		return fullClazzName;
	}

	public String getPackageName() {
		return packageName;
	}

	public boolean isLangType() {
		return langType;
	}

}
