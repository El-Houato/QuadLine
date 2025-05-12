package com.core.tiles;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;

/**
 * A specialized tile that, when executed, performs a rotation on itself and a linked tile.
 * The rotation is applied through indirect and direct graph bindings to simulate rotational behavior
 * between connected nodes. This tile type is useful for creating dynamic interactions in a grid-based
 * system where one tile’s action affects another.
 * 
 * <p>When bound to a graph, this tile establishes bi-directional rotation links (both direct and indirect)
 * between its nodes. If another tile is linked via {@code linkedTile}, the same type of links will be 
 * established for that tile as well.</p>
 * 
 * <p>Executing this tile causes it to trigger a {@code DIRECT_ROTATION} action on both itself and the 
 * linked tile (if any), allowing for synchronized behavior.</p>
 * 
 * @author Marc Younan
 */
public class LinkedRotationTile extends Tile {
    
    /**
     * A reference to another tile that should be rotated in sync with this tile.
     */
    private Tile linkedTile;

    /**
     * Constructs a {@code LinkedRotationTile} with the specified position, number of sides,
     * and a tile to link to for simultaneous rotation.
     *
     * @param i the i-position in the grid
     * @param j the j-position in the grid
     * @param sides the number of sides (nodes) for this tile
     * @param t the tile to link for rotation
     */
    public LinkedRotationTile(int i, int j, int sides, Tile t) {
        super(i, j, sides);
        this.linkedTile = t;
        this.type = "LINKED_ROTATION";
    }

    /**
     * Sets or updates the tile that should be linked for simultaneous rotation.
     *
     * @param linkedTile the tile to link
     */
    public void setLinkedTile(Tile linkedTile) {
        this.linkedTile = linkedTile;
    }

    /**
     * Binds this tile (and the linked tile, if present) to the provided graph using 
     * rotation-related actions. Each pair of adjacent nodes is linked with both
     * {@code DIRECT_ROTATION} and {@code INDIRECT_ROTATION} actions.
     *
     * @param g the graph to bind the tile nodes to
     */
    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < this.nodes.size(); k++) {
            g.bindNodes(
                this.nodes.get(k % this.sides),
                new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
                this.nodes.get((k + 1) % this.sides)
            );

            g.bindNodes(
                this.nodes.get((k + 1) % this.sides),
                new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
                this.nodes.get(k % this.sides)
            );
        }

        if (linkedTile != null) {
            bindLinkedTile(g);
        }
    }

    /**
     * Binds the linked tile to the graph with rotation-based node links.
     *
     * @param g the graph to bind to
     */
    private void bindLinkedTile(QuadLineGraph g){
        final int i = linkedTile.pos[0] * 2;
        final int j = linkedTile.pos[1] * 2;
        for (int k = 0; k < linkedTile.nodes.size(); k++) {
            g.bindNodes(
                linkedTile.nodes.get(k % linkedTile.sides),
                new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
                linkedTile.nodes.get((k + 1) % linkedTile.sides)
            );

            g.bindNodes(
                linkedTile.nodes.get((k + 1) % linkedTile.sides),
                new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
                linkedTile.nodes.get(k % linkedTile.sides)
            );
        }
    }

    /**
     * Executes a {@code DIRECT_ROTATION} action on this tile and the linked tile (if one exists).
     * This allows coordinated rotation effects in the graph.
     *
     * @param g the graph where the rotation is executed
     */
    @Override
    public void execute(QuadLineGraph g) {
        System.out.println("[LinkedRotationTile] Executing on tile at (" + this.pos[0] + ", " + this.pos[1] + ")");
        GraphLabel actionLabel = new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION);
        g.execute(actionLabel, true);

        if (linkedTile != null) {
            System.out.println("[LinkedRotationTile] Executing on linked tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
            g.execute(new GraphLabel(linkedTile.pos[0] * 2, linkedTile.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION), false);
        }
    }
}
