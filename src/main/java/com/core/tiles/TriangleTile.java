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
 * Represents a triangular tile that can be rotated within a grid-based system.
 * The tile has 3 nodes and an orientation (either UP or DOWN), which affects
 * how its node offsets are calculated and positioned.
 *
 * <p>
 * When executed, it triggers a {@code DIRECT_CLOCKWISE_ROTATION} action on the
 * associated
 * {@link QuadLineGraph} and plays a rotation sound.
 * </p>
 * 
 * <p>
 * The triangle can bind its nodes with both {@code INDIRECT_CLOCKWISE_ROTATION}
 * and
 * {@code DIRECT_CLOCKWISE_ROTATION} links to simulate a rotational behavior in
 * the graph.
 * </p>
 * 
 * @author YourName
 */
public class TriangleTile extends Tile {

    /**
     * Possible orientations for the triangle tile, determining its node layout.
     */
    public enum Orientation {
        UP("UP"), DOWN("DOWN");

        private final String value;

        Orientation(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static Orientation fromInt(String value) {
            for (Orientation or : Orientation.values()) {
                if (or.getValue().equals(value)) {
                    return or;
                }
            }
            throw new IllegalArgumentException("Unknown orientation value: " + value);
        }
    }

    private final Orientation orientation;

    /**
     * Constructs a {@code TriangleTile} at a specific grid location with the given
     * orientation.
     *
     * @param i           the i-position (column index)
     * @param j           the j-position (row index)
     * @param orientation the triangle orientation (UP or DOWN)
     */
    public TriangleTile(int i, int j, Orientation orientation) {
        super(i, j, 3);
        this.orientation = orientation;
    }

    @Override
    public String getType() {
        return "TRIANGLE";
    }

    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    /**
     * Binds the triangle's nodes in the graph using both direct and indirect
     * rotation actions.
     *
     * @param g the graph to bind nodes to
     */
    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < 3; k++) {
            QuadLineNode from = this.nodes.get(k);
            QuadLineNode to = this.nodes.get((k + 1) % 3);

            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION), to);
            g.bindNodes(to, new GraphLabel(i, j, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), from);
        }
    }

    /**
     * Executes the rotation logic on the graph and plays a sound.
     *
     * @param g the graph in which to execute the rotation
     */
    @Override
    public void execute(QuadLineGraph g) {
        g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), true);
        SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
    }

    /**
     * Returns the node positions relative to the tile's position based on
     * orientation.
     *
     * @return list of int arrays representing node offsets
     */
    public List<int[]> getNodeOffsets() {
        List<int[]> offsets = new ArrayList<>();
        if (orientation == Orientation.UP) {
            offsets.add(new int[] { 0, 0 }); // bottom-left
            offsets.add(new int[] { 2, 0 }); // bottom-right
            offsets.add(new int[] { 1, -2 }); // top-center
        } else {
            offsets.add(new int[] { 1, 2 }); // bottom-center
            offsets.add(new int[] { 2, 0 }); // top-right
            offsets.add(new int[] { 0, 0 }); // top-left
        }
        return offsets;
    }

    /**
     * Returns the current orientation of the triangle.
     *
     * @return the tile's orientation
     */
    public Orientation getOrientation() {
        return orientation;
    }
}
