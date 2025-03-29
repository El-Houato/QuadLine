package com.core.tiles;

import com.core.graph.QuadLineGraph;
import com.model.UndoRedoModel;
import javax.swing.ImageIcon;

public abstract class TileDecorator extends Tile {
    protected Tile decoratedTile;
    
    public TileDecorator(Tile tile) {
        super(tile.getIPos(), tile.getJPos(), tile.sides);
        this.decoratedTile = tile;
        this.nodes = tile.getNodes();
    }
    
    @Override
    public String getType() {
        return decoratedTile.getType();
    }
    
    @Override
    public ImageIcon getIcon() {
        return decoratedTile.getIcon();
    }
    
    @Override
    public void bind(QuadLineGraph g) {
        decoratedTile.bind(g);
    }
    
    @Override
    public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
        decoratedTile.execute(g, undoRedo);
    }
}