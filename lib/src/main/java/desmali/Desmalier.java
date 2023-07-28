package desmali;

import desmali.fs.walker.TreeWalker;
import desmali.yaml.LoadConfig;

public class Desmalier {

	public static void main(String[] args) throws Throwable {

		// TODO Auto-generated method stub
		System.out.println("De-smali v0.0.1 (c) 2023");
		
		LoadConfig loader = new LoadConfig();
		
		loader.run();
		
		//TreeWalker.walkFileTreeAndSearch(System.getProperty("user.dir") + "/../../cathack/", "smali_classes");
	}

}
