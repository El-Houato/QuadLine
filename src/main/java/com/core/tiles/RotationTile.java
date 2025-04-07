package com.core.tiles;

import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.core.graph.*;
import com.model.UndoRedoModel;

public class RotationTile extends Tile {
	private DirectionType directionType;

	public RotationTile(int i, int j, int sides, DirectionType directionType) {
		super(i, j, sides);
		this.directionType = directionType;
	}

	// Getters:
	@Override
	public String getType() {
		return "ROTATION";
	}

	// TransitionTile logic
	@Override
	public void bind(QuadLineGraph g) {
		// Get all adjascent edges (nodes)
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		// Bind nodes
		for (int k = 0; k < this.nodes.size(); k++) {
			// DirectionType : INDIRECT
			g.bindNodes(
				this.nodes.get(k % this.sides),
				new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
				this.nodes.get((k + 1) % this.sides)
			);

			// DirectionType : DIRECT
			g.bindNodes(
				this.nodes.get((k + 1) % this.sides),
				new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
				this.nodes.get(k % this.sides)
			);
		}
	}

	@Override
	public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
		System.out.println("ROTATING !!!");
		g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION), undoRedo);
		SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
	}
}
