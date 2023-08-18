package desmali.source.processors.model.blocks;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import desmali.source.processors.model.CodeLine;

@JsonIgnoreProperties(value = { "parent" })
public class BlockTree {

	private final String name;
	private final BlockTree parent;
	private Map<String, BlockTree> children;
	private List<CodeLine> lines;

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

	public List<CodeLine> getLines() {
		return lines;
	}

	public void addChild(BlockTree block) {
		if (children == null) {
			children = new HashMap<String, BlockTree>();
		}
		children.put(block.getName(), block);
	}

	public void addLine(CodeLine codeLine) {
		if (lines == null) {
			lines = new ArrayList<CodeLine>();
		}
		lines.add(codeLine);
	}

}
