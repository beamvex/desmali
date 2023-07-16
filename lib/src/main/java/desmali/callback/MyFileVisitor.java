package desmali.callback;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

import org.apache.commons.lang3.StringUtils;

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
         System.out.println(file.toString());
     }
     return FileVisitResult.CONTINUE;
 }
}
