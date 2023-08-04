package desmali.source.processors;

import java.io.File;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.TimeZone;

import desmali.Utils;
import desmali.source.processors.cache.ProcessorCache;
import desmali.yaml.LoadConfig;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateExceptionHandler;

public class OutputFTL implements Processor {

	@Override
	public String process(String className, String input) {

		try {

			String templatePath = LoadConfig.getString("FTLTemplate");

			Object classObj = ProcessorCache.get("CLASS_OBJECT");

			Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);
			cfg.setDirectoryForTemplateLoading(new File("src/main/resources"));
			// Recommended settings for new projects:
			cfg.setDefaultEncoding("UTF-8");
			cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
			cfg.setLogTemplateExceptions(false);
			cfg.setWrapUncheckedExceptions(true);
			cfg.setFallbackOnNullLoopVariable(false);
			cfg.setSQLDateAndTimeTimeZone(TimeZone.getDefault());

			Template temp = cfg.getTemplate(templatePath);

			/* Merge data-model with template */
			Writer out = new StringWriter();
			temp.process(classObj, out);

			return out.toString();

		} catch (Throwable t) {
			Utils.soften(t);

			return null;
		}
	}

}
