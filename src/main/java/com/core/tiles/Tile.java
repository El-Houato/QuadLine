package com.core.tiles;

import com.util.Observer;
import com.util.Observable;

import com.core.segments.Segment;

public class Tile extends Observable {
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public enum DirectionType {
        DIRECT, INDIRECT
    }

    protected final int[] pos;
    protected final int sides;

    /* This mechanic is similar to the one used for cells automata.
     * The goal here is to achieve a save of all the next segments 
     * position without having to instantiate a second version of
     * all the level tiles.
     *
     * This is known as the read and write mechanism.
    */
    protected final Segment[] currentSegments;
    protected final Segment[] nextSegments;

    public Tile(int i, int j, int sides) {
        this.pos = new int[]{i, j}; // Set tile position
        this.sides = sides;

        this.currentSegments = new Segment[sides];
        this.nextSegments = new Segment[sides];
    }

    // Getters
    public String getType() { return "INERT"; } // Because this tile is inert

    public int[] getPos() { return this.pos; }
    public int getIPos() { return this.pos[0]; }
    public int getJPos() { return this.pos[1]; }

    /** Creates a new instance of a Segment array to avoid modyfing the
     * real Segment[] array without permission.
     * 
     * @return Segment[this.edges]
    */
    public Segment[] getEdges() {
        final Segment[] edges = new Segment[this.sides];

        for (int i = 0; i < this.sides; i++) {
            edges[i] = this.currentSegments[i];
        }
        
        return edges;
    }
    public Segment getEdge(int i) { return this.currentSegments[i]; }

    // Setters:
    // No setters are needed

    // Tile logic
    public void bind(Tile[][] tiles) {
        /* Tile class does absolutly nothing here
         * because it doesn't bind
         * with any other tile...
        */
    }

    public void execute(int x, int y, boolean isDirect) {
        /* Direct and indirect here respectivly refer to:
         * - for rotation tiles: Clockwise (CW) and Anticlockwise (ACW)
         * - for translation tiles: The same direction or the opposite
        */
    }
}
