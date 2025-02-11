package com.core.tiles;

import com.util.Observer;
import com.util.Observable;

import com.core.graph.*;
import com.core.segments.Segment;
import com.ui.ImageLoader;

import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.ImageIcon;

public class Tile extends Observable {
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public enum DirectionType {
        DIRECT, INDIRECT
    }

    protected final int[] pos;
    protected final int sides;

    protected ArrayList<Node> nodes; // LEFT, UP, RIGHT, DOWN

    public Tile(int i, int j, int sides) {
        this.pos = new int[]{i, j}; // Set tile position

        this.nodes = new ArrayList<Node>();

        this.sides = sides;
    }

    // Getters
    public String getType() { return "INERT"; } // Because this tile is inert

    public int[] getPos() { return this.pos; }
    public int getIPos() { return this.pos[0]; }
    public int getJPos() { return this.pos[1]; }

     public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    /** Creates a new instance of a Segment array to avoid modyfing the
     * real Segment[] array without permission.
     * 
     * @return Segment[this.nodes]
    */
    public Node[] getEdges() {
        final Node[] nodes = new Node[this.sides];

        for (int i = 0; i < this.sides; i++) {
            nodes[i] = this.nodes.get(i);
        }
        
        return nodes;
    }

    public Node getEdge(int i) { return this.nodes.get(i); }

    // Setters
    public void addEdge(Node node) {
        this.nodes.add(node);
    }

    public void addEdges(Node... nodes) {
        for (int i = 0; i < nodes.length; i++) {
            this.nodes.add(nodes[i]);
        }
    }

    // Tile logic
    public void bind(Graph g) {
        /* Tile class does absolutly nothing here
         * because it doesn't bind
         * with any other tile...
        */
    }

    public void execute(Graph g) {
        /* Direct and indirect here respectivly refer to:
         * - for rotation tiles: Clockwise (CW) and Anticlockwise (ACW)
         * - for translation tiles: The same direction or the opposite
        */
    }

    // Displaying methods
    public void display() {
        System.out.println("---------- Tile nodes ----------");
        for (int i = 0; i < this.nodes.size(); i++) {
            System.out.println(this.nodes.get(i).toString());
        }
    }
}
