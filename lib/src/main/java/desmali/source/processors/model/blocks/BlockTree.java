package desmali.source.processors.model.blocks;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(value = { "parent" })
public class BlockTree {

	private final String name;
	private final BlockTree parent;
	private final Map<String, BlockTree> children = new HashMap<String, BlockTree>();

	public BlockTree(BlockTree parent, String name) {
		this.name = name;
		this.parent = parent;
	}

	public BlockTree(String name) {
		this.name = name;
		this.parent = null;
	}

	public String getName() {
		return name;
	}

	public BlockTree getParent() {
		return parent;
	}

	public Map<String, BlockTree> getChildren() {
		return children;
	}

}
