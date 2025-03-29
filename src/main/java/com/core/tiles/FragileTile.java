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
        if (this.usesLeft > 0) {
            this.usesLeft--;
            super.execute(g, undoRedo);
        }
		else if (this.usesLeft == 0){
			this.setIcon("INERT");
		}
    }
    
    @Override
    public String getType() {
        return "FRAGILE_" + super.getType();
    }
}
