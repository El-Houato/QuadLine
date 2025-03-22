package com.core.tiles;

import com.util.Verbose;

import com.core.graph.*;
import com.view.ui.UndoRedoUI;

public class RotationTile extends Tile implements Verbose {
	private Tile.DirectionType directionType = null;

	public RotationTile(int i, int j, int sides) {
		super(i, j, sides);
	}

	//Getters:
	@Override
	public String getType() { return "ROTATION"; }


	// TransitionTile logic
	@Override
	public void bind(Graph g) {
		// Get all adjascent edges (nodes)
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		// Bind nodes
		for (int k = 0; k < this.nodes.size(); k++) {
			// DirectionType : INDIRECT
			g.bindNodes(
				this.nodes.get(k % this.sides),
				new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
				this.nodes.get((k+1) % this.sides)
			);

			// DirectionType : DIRECT
			g.bindNodes(
				this.nodes.get((k+1) % this.sides),
				new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
				this.nodes.get(k % this.sides)
			);
		}
	}

	@Override
	public void execute(Graph g, UndoRedoUI undoRedo) {
		g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION), undoRedo);
	}
}
