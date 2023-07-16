package desmali;

import desmali.fs.walker.TreeWalker;

public class Desmalier {

	public static void main(String[] args) throws Throwable {

		// TODO Auto-generated method stub
		System.out.println("test this");
		
		TreeWalker.walkFileTreeAndSearch(System.getProperty("user.dir") + "/../../cathack/", "smali_classes");
	}

}
