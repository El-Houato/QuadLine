package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.core.graph.QuadLineNode;
import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.ImageLoader;

/**
 * Represents a hexagonal tile (flat-top orientation) used in the QuadLine game.
 * It contains 6 nodes, each located at a vertex of the hexagon, and defines
 * their positions and connections for rotation behavior.
 * 
 * Nodes are ordered as follows (for correct clockwise rotation):
 * <ul>
 *   <li>0 - Top-Left</li>
 *   <li>1 - Top-Right</li>
 *   <li>2 - Right</li>
 *   <li>3 - Bottom-Right</li>
 *   <li>4 - Bottom-Left</li>
 *   <li>5 - Left</li>
 * </ul>
 * 
 * @author Marc YOUNAN
 */
public class HexTile extends Tile {

    /**
     * Constructs a new HexTile at the given grid coordinates.
     * 
     * @param i The row index in the grid.
     * @param j The column index in the grid.
     */
    public HexTile(int i, int j) {
        super(i, j, 6);
    }

    /**
     * Returns the type identifier for this tile.
     *
     * @return "HEX"
     */
    @Override
    public String getType() {
        return "HEX";
    }

    /**
     * Returns the image icon associated with this hex tile.
     *
     * @return An ImageIcon representing the hex tile.
     */
    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    /**
     * Returns the relative coordinates of the 6 nodes surrounding a flat-top hexagon.
     * 
     * The offsets define the positions of each node around the tile center.
     * These are used to place the nodes correctly within the game grid.
     *
     * @return A list of 6 int arrays, each containing a relative (i, j) coordinate.
     */
    @Override
    public List<int[]> getNodeOffsets() {
        List<int[]> offsets = new ArrayList<>();
        offsets.add(new int[] { -1, -1 }); // 0: Top-Left
        offsets.add(new int[] { 1, -1 });  // 1: Top-Right
        offsets.add(new int[] { 2,  0 });  // 2: Right
        offsets.add(new int[] { 1,  1 });  // 3: Bottom-Right
        offsets.add(new int[] { -1, 1 });  // 4: Bottom-Left
        offsets.add(new int[] { -2, 0 });  // 5: Left
        return offsets;
    }

    /**
     * Binds the rotation paths between this tile's nodes in the graph.
     * Each node is connected to its clockwise and counter-clockwise neighbor.
     *
     * @param g The graph to which the tile belongs.
     */
    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < 6; k++) {
            QuadLineNode from = this.nodes.get(k);
            QuadLineNode toCW = this.nodes.get((k + 1) % 6);   // Clockwise neighbor
            QuadLineNode toACW = this.nodes.get((k + 5) % 6);  // Counter-clockwise neighbor

            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION), toCW);
            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), toACW);
        }
    }

    /**
     * Executes a clockwise rotation on this tile by triggering the appropriate action
     * in the graph and playing the associated sound effect.
     *
     * @param g The graph in which to execute the rotation.
     */
    @Override
    public void execute(QuadLineGraph g) {
        g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), true);
        SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
    }
}
