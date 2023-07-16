package desmali.fs.walker;

import java.nio.file.Files;
import java.nio.file.Paths;

import desmali.callback.MyFileVisitor;
 
//Java sample program to iterate through directory tree
// Uses the walkFileTree method
public class TreeWalker {
    
 
    public static void walkFileTreeAndSearch(String rootFolder,String search) throws Exception {
        Files.walkFileTree(Paths.get(rootFolder), new MyFileVisitor(search));
    }
}

