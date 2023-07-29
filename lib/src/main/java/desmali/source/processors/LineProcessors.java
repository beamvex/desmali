package desmali.source.processors;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;

public class LineProcessors implements Processor {

	private final static Indent INDENT = new Indent();

	private final static Pattern NOP_PATTERN = Pattern.compile("(.*)(nop)(.*)");
	private final static Pattern COMMENTS_PATTERN = Pattern.compile("#(.*)");
	private final static Pattern LOCALS_PATTERN = Pattern.compile("(.*)(\\.)(locals) (.*)");
	private final static Pattern PROLOGUE_PATTERN = Pattern.compile("(.*)(\\.)(prologue)(.*)");
	private final static Pattern LINES_PATTERN = Pattern.compile("(.*)(\\.)(line) (.*)");
	private final static Pattern CLASSNAME_PATTERN = Pattern.compile("(.*[: \\(\\);,]{1})(L[^;]+;)(.*)");
	private final static Pattern FIELD_PATTERN = Pattern.compile("(\\.field )(.*) ([^ :]*):(.*) = (.*)");
	private final static Pattern FIELD_PATTERN2 = Pattern.compile("(\\.field )(.*) ([^ :]*):(.*)");
	private final static Pattern METHOD_PATTERN = Pattern.compile("(\\.method )(.*) ([^ \\(]*)\\((.*)\\)(.*)");
	private final static Pattern END_METHOD_PATTERN = Pattern.compile(".*(\\.end method)(.*)");
	private final static Pattern CONSTRUCTOR_PATTERN = Pattern
			.compile("(\\.method )(.*) (constructor <init>)\\(([^\\)]*)\\)V");
	private final static Pattern CONSTRUCTOR_PATTERN2 = Pattern
			.compile("(\\.method )static (constructor <clinit>\\(\\)V)");
	private final static Pattern RETURN_VOID_PATTERN = Pattern.compile("(.*)return-void");

	private final static Pattern CLASSLINE_PATTERN = Pattern.compile("\\.class ([A-Za-z ]+) ([A-Za-z0-9\\.\\$-_]+).*");
	private final static Pattern CLASSLINE_PATTERN2 = Pattern.compile("\\.class ([A-Za-z0-9\\.\\$-_]+).*");
	private final static Pattern SUPER_PATTERN = Pattern.compile("\\.super ([A-Za-z0-9\\.\\$-_]+).*");

	private final static LineProcessor PROCESSORS[] = new LineProcessor[] {
			new RegEx(NOP_PATTERN, new NullMatchProcessor()), new RemoveBlankLines(),
			new RegEx(LOCALS_PATTERN, new StringMatchProcessor("%2$s// %4$s %5$s")),
			new RegEx(PROLOGUE_PATTERN, new StringMatchProcessor("%2$s// DEBUG PROLOGUE START")),
			new RegEx(LINES_PATTERN, new StringMatchProcessor("%2$s// %4$s %5$s")),
			new RegEx(COMMENTS_PATTERN, new StringMatchProcessor("//%2$s"), INDENT),
			new RegEx(RETURN_VOID_PATTERN, new StringMatchProcessor("%2$sreturn;")), new SeparateClasses(),
			new RegEx(CLASSNAME_PATTERN, new ClassNames(), new StringMatchProcessor("%2$s%3$s%4$s")),
			new RegEx(CLASSLINE_PATTERN, new SetValue(ProcessorCache.FQ_CLASS_NAME, 2),
					new SetValue(ProcessorCache.MODIFIER, 1), new ClassNameLine(), new NullMatchProcessor()),
			new RegEx(CLASSLINE_PATTERN2, new SetValue(ProcessorCache.FQ_CLASS_NAME, 1), new ClassNameLine(),
					new NullMatchProcessor()),
			new RegEx(SUPER_PATTERN, new SetValue(ProcessorCache.EXTENDS, 1), new NullMatchProcessor()),
			new RegEx(FIELD_PATTERN, new FixIntrinsicTypes(4),
					new StringMatchProcessor("%3$s %5$s %4$s = %6$s;"), INDENT),
			new RegEx(FIELD_PATTERN2, new FixIntrinsicTypes(4), new StringMatchProcessor("%3$s %5$s %4$s;"),
					INDENT),
			new RegEx(CONSTRUCTOR_PATTERN, new GetValue(ProcessorCache.CLASS_NAME, 3),
					new StringMatchProcessor("%3$s %4$s(%5$s) {"), new SetFlag(ProcessorCache.IN_METHOD, true)),
			new RegEx(CONSTRUCTOR_PATTERN2, new StringMatchProcessor("static {"),
					new SetFlag(ProcessorCache.IN_METHOD, true)),
			new RegEx(METHOD_PATTERN, new FixIntrinsicTypes(5),
					new StringMatchProcessor("%3$s %6$s %4$s(%5$s) {"), new SetFlag(ProcessorCache.IN_METHOD, true)),
			new FlagMatcher(ProcessorCache.IN_METHOD, INDENT), new RegEx(END_METHOD_PATTERN,
					new StringMatchProcessor("}"), INDENT, new SetFlag(ProcessorCache.IN_METHOD, false)) };

	private final LineProcessor[] lineProcessors;

	public LineProcessors(ArrayList<Object> lineProcessors)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException, IllegalArgumentException,
			InvocationTargetException, NoSuchMethodException, SecurityException {
		// TODO Auto-generated constructor stub

		List<LineProcessor> processorList = new ArrayList<LineProcessor>();

		for (Object processor : lineProcessors) {
			System.out.println(processor);
			processorList.add(Utils.loadProcessor(LineProcessor.class, processor));
		}

		this.lineProcessors = processorList.toArray(new LineProcessor[] {});
	}

	@Override
	public String process(String input) {
		final String eol = System.getProperty("line.separator");
		StringBuilder result = new StringBuilder();
		Scanner scanner = new Scanner(input);
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			for (LineProcessor lp : PROCESSORS) {
				line = lp.processLine(line);
				if (line == null) {
					break;
				}
			}
			if (line != null) {
				result.append(line).append(eol);
			}
		}
		scanner.close();
		return result.toString();
	}

}
