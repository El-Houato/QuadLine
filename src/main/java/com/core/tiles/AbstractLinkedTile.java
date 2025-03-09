package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractLinkedTile extends Tile {
    protected List<AbstractLinkedTile> linkedTiles;

    public AbstractLinkedTile(int i, int j, int sides) {
        super(i, j, sides);
        this.linkedTiles = new ArrayList<>();
    }

    public void addLinkedTile(AbstractLinkedTile tile) {
        if (tile != null && !linkedTiles.contains(tile)) {
            linkedTiles.add(tile);
            tile.addLinkedTile(this);
        }
    }

    public List<AbstractLinkedTile> getLinkedTiles() {
        return linkedTiles;
    }
}
