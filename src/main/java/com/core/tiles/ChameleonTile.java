package com.core.tiles;

import java.util.ArrayList;

import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.model.UndoRedoModel;
import com.view.ui.ImageLoader;

public class ChameleonTile extends Tile {
    public enum TileState {
        ROTATION, WEAK_TRANSLATION, STRONG_TRANSLATION;
    }

    private final DirectionType directionType;
    private final Direction direction;
    private final ArrayList<Tile> tiles;
    private Tile currentTile;

    private TileState currentState;
    /**
     * An array containing all possible values of the TileState enumeration.
     * This is used to represent the different states that a tile can have.
     */
    private TileState[] states = TileState.values();

    public ChameleonTile(int i, int j, int sides, Direction dir, DirectionType directionType) {
        super(i, j, sides);
        this.direction = dir;
        this.directionType = directionType;
        System.out.println(this.directionType.toString());

        this.tiles = new ArrayList<>();
        this.tiles.add(new RotationTile(i, j, sides, this.directionType));
        this.tiles.add(new WeakTranslationTile(i, j, sides, this.direction));
        this.tiles.add(new StrongTranslationTile(i, j, sides, this.direction));

        this.currentTile = tiles.get(0);
        this.currentState = TileState.ROTATION;
    }

    @Override
    public String getType() {
        return this.currentTile.getType();
    }

    @Override
    public void bind(QuadLineGraph g) {
        this.tiles.get(0).bind(g);
        this.tiles.get(1).bind(g);
        this.tiles.get(2).bind(g);

        g.display();
    }

    @Override
    public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
        this.currentTile.execute(g, undoRedo);
        updateState();
    }

    private void updateState() {
        int currentIndex = currentState.ordinal();
        currentIndex = (currentIndex + 1) % states.length; // Cycle à travers les états
        currentState = states[currentIndex];
        currentTile = tiles.get(currentIndex);
    }

    public Direction getDirection() {
        return this.direction;
    }

    public DirectionType getDirectionType() {
        return this.directionType;
    }

    public Tile getCurrentTile() {
        return this.currentTile;
    }

    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }
}