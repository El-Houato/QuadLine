package com.core;

import com.core.segments.*;
import com.core.graph.QuadLineNode;

import java.util.ArrayList;
import java.util.List;

/**
 * LevelState représente un état figé du niveau à un instant T,
 * utilisé pour l'undo/redo.
 */
public class LevelState {
	private final List<QuadLineNode> savedNodes;

	public LevelState(List<QuadLineNode> currentNodes) {
		this.savedNodes = deepCopyNodes(currentNodes);
	}

	private List<QuadLineNode> deepCopyNodes(List<QuadLineNode> nodes) {
		List<QuadLineNode> copies = new ArrayList<>();
		for (QuadLineNode node : nodes) {
			//copies.add(node.deepCopy()); // ⚠️ Assure-toi que deepCopy() existe dans QuadLineNode
		}
		return copies;
	}

	public void applyTo(List<QuadLineNode> targetNodes) {
		for (int i = 0; i < targetNodes.size(); i++) {
			//targetNodes.get(i).copyFrom(savedNodes.get(i)); // ⚠️ Implémente copyFrom() dans QuadLineNode
		}
	}
}
