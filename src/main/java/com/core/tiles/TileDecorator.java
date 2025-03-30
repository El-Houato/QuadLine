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
        return this.decoratedTile.getType();
    }
    
    @Override
    public ImageIcon getIcon() {
        ImageIcon icon = decoratedTile.getIcon();
        System.out.println("Icône renvoyée par le décorateur : " + icon.toString());
        return icon;
    }

    @Override
    public void setIcon(String type) {
        this.decoratedTile.setIcon(type);
        System.out.println("Icône dans le décorateur mise à jour avec le type : " + this.decoratedTile.getIcon());
    }
    
    @Override
    public void bind(QuadLineGraph g) {
        this.decoratedTile.bind(g);
    }
    
    @Override
    public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
        this.decoratedTile.execute(g, undoRedo);
    }
}