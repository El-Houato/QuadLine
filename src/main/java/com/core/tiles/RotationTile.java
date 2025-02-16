package com.core.tiles;

import com.core.graph.*;

public class RotationTile extends Tile {
	private Tile.DirectionType directionType = null;

	public RotationTile(int i, int j, int sides) {
		super(i, j, sides);
	}

	//Getters:
	@Override
	public String getType() { 
		String res = "";
		switch(this.directionType) {
			case Tile.DirectionType.DIRECT:
				res = "TRANSLATION-DIRECT";
				break;
			case Tile.DirectionType.INDIRECT:
				res = "TRANSLATION-INDIRECT";
				break;
		}
		return res;
	}


	// TransitionTile logic
	@Override
	public void bind(Graph g) {
		// Get all adjascent edges (nodes)
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		// Bind nodes
		for (int k = 0; k < this.nodes.size(); k++) {
			// DirectionType : DIRECT
			g.bindNodes(
				this.nodes.get(k % this.sides),
				i + "_" + j + "-cw",
				this.nodes.get((k+1) % this.sides)
			);

			// DirectionType : INDIRECT
			g.bindNodes(
				this.nodes.get((k+1) % this.sides),
				i + "_" + j + "-acw",
				this.nodes.get(k % this.sides)
			);
		}
	}

	@Override
	public void execute(Graph g) {
		g.execute(this.pos[0] * 2, this.pos[1] * 2, "cw");
	}
}
