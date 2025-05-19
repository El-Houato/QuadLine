package com.core.tiles;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.ImageLoader;

import javax.swing.ImageIcon;


/**
 * Represents a special tile that performs a rotation on segments passing through it.
 * The direction of the rotation (clockwise or counter-clockwise) is defined by a {@link DirectionType}.
 * 
 * RotationTile can support any number of sides (typically 4, 6, etc.), and handles
 * automatic binding of rotational paths between nodes based on the rotation direction.
 * 
 * This tile does not define its own node layout and relies on its superclass to manage nodes.
 * 
 * @author Ouahid HOUAT 
 * @author Maxence ABRILE
 * @author Mohammed IBRIR
 * @author Marc YOUNAN
 */
public class RotationTile extends Tile {
	private DirectionType directionType;

	/**
	 * Constructs a RotationTile with a specific direction and number of sides.
	 *
	 * @param i             The row index in the grid.
	 * @param j             The column index in the grid.
	 * @param sides         The number of sides (and thus nodes) on the tile.
	 * @param directionType The direction type (DIRECT or INDIRECT).
	 */
	public RotationTile(int i, int j, int sides, DirectionType directionType) {
		super(i, j, sides);
		this.type = "ROTATION";
		this.directionType = directionType;
	}

	/**
	 * Constructs a RotationTile with a given number of sides, but no direction type.
	 *
	 * @param i     The row index in the grid.
	 * @param j     The column index in the grid.
	 * @param sides The number of sides.
	 */
	public RotationTile(int i, int j, int sides) {
		this(i, j, sides, null);
	}

	/**
	 * Returns the direction type of this tile.
	 *
	 * @return The {@link DirectionType} of this tile.
	 */
	public DirectionType getDirectionType() {
		return this.directionType;
	}

	/**
	 * Returns the direction type as a string.
	 *
	 * @return The string representation of the direction type.
	 */
	public String getDirectionTypeString() {
		return this.directionType.getValue();
	}

	/**
	 * Returns the type identifier for this tile.
	 *
	 * @return "ROTATION"
	 */
	@Override
	public String getType() {
		return this.type;
	}

	/**
	 * Returns the icon associated with this rotation tile.
	 * Different images are used depending on the rotation direction.
	 *
	 * @return An ImageIcon representing the tile.
	 */
	@Override
	public ImageIcon getIcon() {
		if (this.directionType == DirectionType.DIRECT) {
			return ImageLoader.getImage("ROTATION-DIRECT");
		} else {
			return ImageLoader.getImage("ROTATION-INDIRECT");
		}
	}

	/**
	 * Binds nodes for this tile in the graph, allowing rotations based on the
	 * tile's direction type. Each node is connected to its neighbor in both
	 * clockwise and counter-clockwise directions, with the appropriate rotation labels.
	 *
	 * @param g The {@link QuadLineGraph} in which to register the bindings.
	 */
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

	/**
	 * Executes the rotation action associated with this tile in the graph.
	 * Plays a sound effect after applying the action.
	 *
	 * @param g The {@link QuadLineGraph} on which the rotation is performed.
	 */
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
