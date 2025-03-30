package com.core.tiles;
import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.model.UndoRedoModel;
import com.view.ui.ImageLoader;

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
        System.out.println("Type de l'image: " + this.getIcon().toString());
    }
    
    @Override
    public String getType() {
        return "FRAGILE_" + super.getType();
    }

    @Override
    public void setIcon(String type) {
        super.setIcon(type);
    }

}
