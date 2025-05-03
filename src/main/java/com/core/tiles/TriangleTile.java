package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

import com.core.graph.*;
import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.ImageLoader;

public class TriangleTile extends Tile {
    public enum Orientation { 
        UP("UP") , DOWN("DOWN");

        private String value;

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
			throw new IllegalArgumentException("Valeur de direction inconnue : " + value);
		}
    }

    private Orientation orientation;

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

    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < 3; k++) {
            QuadLineNode from = this.nodes.get(k);
            QuadLineNode to = this.nodes.get((k + 1) % 3);

            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION), to);
            g.bindNodes(to, new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION), from);
        }
    }

    @Override
    public void execute(QuadLineGraph g) {
        System.out.println("execution triangle");
        g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION));
        SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
    }

    // Points for equilateral triangle centered on (i,j), scaled in a 2x2 grid
    public List<int[]> getNodeOffsets() {
        List<int[]> offsets = new ArrayList<>();
        if (orientation == Orientation.UP) {
            offsets.add(new int[]{0, 0});   // down-left
            offsets.add(new int[]{2, 0});   // down-right
            offsets.add(new int[]{1, -2});  // up
        } else {
            offsets.add(new int[]{1, 2});   // down
            offsets.add(new int[]{2, 0});   // up-right
            offsets.add(new int[]{0, 0});   // up-left
        }
        return offsets;
    }


    public Orientation getOrientation() {
        return orientation;
    }
}
