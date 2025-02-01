package com.core.tiles;

public class TranslationTile extends Tile {
	private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public TranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	// TransitionTile logic
	@Override
	public void bind(Tile[][] tiles) {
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
