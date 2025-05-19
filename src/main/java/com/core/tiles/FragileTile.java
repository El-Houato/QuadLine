package com.core.tiles;

import com.core.graph.QuadLineGraph;

public class FragileTile extends TileDecorator {
    private int usesLeft;

    public FragileTile(Tile tile, int maxUses) {
        super(tile);
        if (maxUses > 7) {
            this.usesLeft = 7;
        } else {
            this.usesLeft = maxUses;
        }
    }

    public int getUsesLeft() {
        return this.usesLeft;
    }

    @Override
    public void execute(QuadLineGraph g) {
        if (this.usesLeft > 0) {
            this.usesLeft--;
            super.execute(g);
        } else if (this.usesLeft == 0) {
            this.setType("INERT");
        }
    }

    // @Override
    // public String getType() {
    // return "FRAGILE_" + super.getType();
    // }

    @Override
    public void setType(String t) {
        super.setType(t);
    }

    @Override
    public void copyFrom(Tile other) {
        if (other instanceof FragileTile) {
            FragileTile otherFragileTile = (FragileTile) other;
            this.usesLeft = otherFragileTile.usesLeft;
        }
    }

}
