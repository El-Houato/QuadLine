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
