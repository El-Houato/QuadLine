package com.core.tiles;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.ImageLoader;

import javax.swing.ImageIcon;

public class RotationTile extends Tile {
	private DirectionType directionType;

	public RotationTile(int i, int j, int sides, DirectionType directionType) {
		super(i, j, sides);
		this.type = "ROTATION";
		this.directionType = directionType;
	}

	public RotationTile(int i, int j, int sides) {
		this(i, j, sides, null);
	}

	public DirectionType getDirectionType() {
		return this.directionType;
	}

	public String getDirectionTypeString() {
		return this.directionType.getValue();
	}

	// Getters:
	@Override
	public String getType() {
		return this.type;
	}

	@Override
	public ImageIcon getIcon() {
		if (this.directionType == DirectionType.DIRECT) {
			return ImageLoader.getImage("ROTATION-DIRECT");
		} else {
			return ImageLoader.getImage("ROTATION-INDIRECT");
		}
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
					new GraphLabel(i, j,
							this.directionType == DirectionType.DIRECT
									? GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION
									: GraphLabel.Action.DIRECT_COUNTER_CLOCKWISE_ROTATION),
					this.nodes.get((k + 1) % this.sides));

			// DirectionType : DIRECT
			g.bindNodes(
					this.nodes.get((k + 1) % this.sides),
					new GraphLabel(i, j,
							this.directionType == DirectionType.DIRECT
									? GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION
									: GraphLabel.Action.INDIRECT_COUNTER_CLOCKWISE_ROTATION),
					this.nodes.get(k % this.sides));
		}
	}

	@Override
	public void execute(QuadLineGraph g) {
		if (this.directionType == DirectionType.DIRECT) {
			g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION),
					true);
		} else {
			g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2,
					GraphLabel.Action.DIRECT_COUNTER_CLOCKWISE_ROTATION), true);
		}
		SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
	}

}
