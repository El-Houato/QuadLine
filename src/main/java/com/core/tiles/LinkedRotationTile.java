package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;

/**
 * A specialized tile that, when executed, performs a rotation on itself and a
 * linked tile.
 * The rotation is applied through indirect and direct graph bindings to
 * simulate rotational behavior
 * between connected nodes. This tile type is useful for creating dynamic
 * interactions in a grid-based
 * system where one tile’s action affects another.
 * 
 * <p>
 * When bound to a graph, this tile establishes bi-directional rotation links
 * (both direct and indirect)
 * between its nodes. If another tile is linked via {@code linkedTile}, the same
 * type of links will be
 * established for that tile as well.
 * </p>
 * 
 * <p>
 * Executing this tile causes it to trigger a {@code DIRECT_ROTATION} action on
 * both itself and the
 * linked tile (if any), allowing for synchronized behavior.
 * </p>
 * 
 * @author Marc Younan
 */
public class LinkedRotationTile extends Tile {

    /**
     * A reference to other tiles that should be rotated in sync with this tile.
     */
    private List<Tile> linkedTiles = new ArrayList<>();

    /**
     * Constructs a {@code LinkedRotationTile} with the specified position, number
     * of sides,
     * and a tile to link to for simultaneous rotation.
     *
     * @param i     the i-position in the grid
     * @param j     the j-position in the grid
     * @param sides the number of sides (nodes) for this tile
     * @param linkedTiles     the tiles to link for rotation
     */
    public LinkedRotationTile(int i, int j, int sides, List<Tile> linkedTiles) {
        super(i, j, sides);
        this.linkedTiles = linkedTiles != null ? linkedTiles : new ArrayList<>();
        this.type = "LINKED_ROTATION";
    }


    public LinkedRotationTile(int i, int j, int sides) {
        this(i, j, sides, null);
    }

    /**
     * Sets or updates the tile that should be linked for simultaneous rotation.
     *
     * @param linkedTile the tile to link
     */
    public void addLinkedTile(Tile tile) {
        if (tile != null && !linkedTiles.contains(tile)) {
            linkedTiles.add(tile);
        }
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
                    new GraphLabel(i, j, GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION),
                    this.nodes.get((k + 1) % this.sides));

            g.bindNodes(
                    this.nodes.get((k + 1) % this.sides),
                    new GraphLabel(i, j, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION),
                    this.nodes.get(k % this.sides));
        }

        for (Tile tile : linkedTiles) {
            bindLinkedTile(g, tile);
        }
    }

    /**
     * Binds the linked tile to the graph with rotation-based node links.
     *
     * @param g the graph to bind to
     */
    private void bindLinkedTile(QuadLineGraph g, Tile tile) {
        final int i = tile.pos[0] * 2;
        final int j = tile.pos[1] * 2;

        for (int k = 0; k < tile.nodes.size(); k++) {
            g.bindNodes(
                    tile.nodes.get(k % tile.sides),
                    new GraphLabel(i, j, GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION),
                    tile.nodes.get((k + 1) % tile.sides));

            g.bindNodes(
                    tile.nodes.get((k + 1) % tile.sides),
                    new GraphLabel(i, j, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION),
                    tile.nodes.get(k % tile.sides));
        }
    }

    /**
     * Executes a {@code DIRECT_ROTATION} action on this tile and the linked tile
     * (if one exists).
     * This allows coordinated rotation effects in the graph.
     *
     * @param g the graph where the rotation is executed
     */
    @Override
    public void execute(QuadLineGraph g) {
        final GraphLabel actionLabel = new GraphLabel(this.pos[0] * 2, this.pos[1] * 2,
                GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION);
        g.execute(actionLabel, true);

        for (Tile tile : linkedTiles) {
            g.execute(new GraphLabel(tile.pos[0] * 2, tile.pos[1] * 2,
                GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), true);
        }   
    }
}
