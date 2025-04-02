package com.core.tiles;

import com.core.graph.*;

public class SimpleTranslationTile extends Tile{

    private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public SimpleTranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}
    
}
