package com.core.tiles;

import com.core.graph.*;
public class SimpleTranslationTile extends Tile{

    private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public SimpleTranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}
    
	public Tile.Direction getDirection() {
		return this.direction;
	}

    @Override
	public void bind(QuadLineGraph g) {

        final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		int vOffset = 0;
		int hOffset = 0;

		QuadLineNode node = null;
		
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

    }
    
}
