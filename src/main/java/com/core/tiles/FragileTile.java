package com.core.tiles;
import com.core.graph.QuadLineGraph;
import com.model.UndoRedoModel;

public class FragileTile extends TileDecorator {
	private int usesLeft;
    
    public FragileTile(Tile tile, int maxUses) {
        super(tile);
        this.usesLeft = maxUses;
    }

	public int getUsesLeft() {
		return this.usesLeft;
	}

	@Override
    public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
        if (usesLeft > 0) {
            usesLeft--;
            super.execute(g, undoRedo);
        }
    }
    
    @Override
    public String getType() {
        return "FRAGILE_" + super.getType();
    }
}
