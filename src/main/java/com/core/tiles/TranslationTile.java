package com.core.tiles;

import com.core.graph.*;

public class TranslationTile extends Tile {
	private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public TranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	// Getters
	public Tile.Direction getDirection() {
		return this.direction;
	}

	@Override
	public void bind(Graph g) {
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		int vOffset = 0;
		int hOffset = 0;

		Node node = null;
		Node nextNode; // Used after the if statements
		Node first; // Used after the first while
		Node last; // Used after the second while
		
		if (this.direction == Tile.Direction.UP) {
			vOffset = 2;
			node = this.nodes.get(2);
		}

		if (this.direction == Tile.Direction.DOWN) {
			vOffset = -2;
			node = this.nodes.get(0);
		}

		if (this.direction == Tile.Direction.RIGHT) {
			hOffset = -2;
			node = this.nodes.get(1);
		}

		if (this.direction == Tile.Direction.LEFT) {
			hOffset = 2;
			node = this.nodes.get(3);
		}

		// Get the farthest node
		while ((nextNode = g.getNodeByCoords(node.getIPos() - vOffset, node.getJPos() - hOffset)) != null) {
			node = nextNode;
		}

		first = node;

		while ((nextNode = g.getNodeByCoords(node.getIPos() + vOffset, node.getJPos() + hOffset)) != null) {
			g.bindNodes(
				nextNode,
				new GraphLabel(i, j, GraphLabel.Action.DIRECT_TRANSLATION),
				node
			);

			g.bindNodes(
				node,
				new GraphLabel(i, j, GraphLabel.Action.INDIRECT_TRANSLATION),
				nextNode
			);
		
			node = nextNode;
		}

		last = node;

		// Case to bind the nodes and the last
		g.bindNodes(
			first,
			new GraphLabel(i, j, GraphLabel.Action.DIRECT_TRANSLATION),
			last
		);

		g.bindNodes(
			last,
			new GraphLabel(i, j, GraphLabel.Action.INDIRECT_TRANSLATION),
			first
		);
	}

	@Override
	public void execute(Graph g) {

	}
}
