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
	public Tile.Direction getDirection() { return this.direction; }

	// TransitionTile logic
	@Override
	public void bind(Graph g) {
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		int vOffset = 0;
		int hOffset = 0;
		Node node = null;

		if(this.direction == Tile.Direction.UP) {
			vOffset = -2;
			node = this.nodes.get(3);
		}
		if(this.direction == Tile.Direction.DOWN) {
			vOffset = 2;
			node = this.nodes.get(1);
		}
		if(this.direction == Tile.Direction.RIGHT) {
			hOffset = 2;
			node = this.nodes.get(0);
		}
		if(this.direction == Tile.Direction.LEFT) {
			hOffset = -2;
			node = this.nodes.get(2);
		}

		int k = 1;
		Node nextNode;

		// Get the farthest node
		while((nextNode = g.getNodeByCoords(node.getIPos() - vOffset * k, node.getJPos() - hOffset * k)) != null){
			//int[] coords = node.getCoords();
			node = nextNode;
			k++;
		}

		// Bind all the in front nodes
		while((nextNode = g.getNodeByCoords(node.getIPos() + vOffset * k, node.getJPos() + hOffset * k)) != null){

			g.bindNodes(
				node,
				i + "_" + j + "-tr",
				nextNode
			);

			g.bindNodes(
				nextNode,
				i + "_" + j + "-atr",
				node
			);

		}
		/* The method has to correspond with the 
		 * translation movement.
		*/
	}

	@Override
	public void execute(int i, int j, boolean isDirect) {
		/* The method has to correspond with the 
		 * translation movement.
		*/

	}
}
