package desmali.callback;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

import desmali.source.processors.Processors;

//There are multiple methods to override in SimpleFileVisitor
//We override only the visitFile method.
public class MyFileVisitor extends SimpleFileVisitor<Path> {
 private String search;
 public MyFileVisitor(String s) {
     search = s;
 }
 @Override
 public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
 	
     if(file.toString().contains(search) || StringUtils.isEmpty(search)) {
         String filename = file.toString();
         filename = filename.substring(filename.indexOf(search));
         filename = filename.substring(filename.indexOf(File.separator) + 1);
         filename = filename.replaceAll(".smali", ".java");
         System.out.println(filename);
         
         File outdir = new File("outdir");
         if(!outdir.exists()) {
        	 outdir.mkdirs();
         }
         String input = FileUtils.readFileToString(file.toFile(), StandardCharsets.UTF_8);
         
         String result = Processors.process(input);
         
         FileUtils.writeStringToFile(new File(outdir, filename), result, StandardCharsets.UTF_8, false);
         
     }
     return FileVisitResult.CONTINUE;
 }
}
