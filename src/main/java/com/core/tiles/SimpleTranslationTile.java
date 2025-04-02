package com.core.tiles;

import com.util.graph.GraphLabel;
import com.view.ui.ImageLoader;

import java.util.ArrayList;

import javax.swing.ImageIcon;

import com.core.graph.*;
import com.model.UndoRedoModel;
public class SimpleTranslationTile extends Tile{

    private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public SimpleTranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}
    
	public Tile.Direction getDirection() {
		return this.direction;
	}

    @Override
	public String getType() {
		String res = "";
		switch (this.direction) {
			case UP:
				res = "TRANSLATION-UP";
				break;
			case DOWN:
				res = "TRANSLATION-DOWN";
				break;
			case LEFT:
				res = "TRANSLATION-LEFT";
				break;
			case RIGHT:
				res = "TRANSLATION-RIGHT";
				break;
		}
		return res;
	}

    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    @Override
	public void bind(QuadLineGraph g) {

        final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

        ArrayList<QuadLineNode> nodes = null;

		switch (this.direction) {
			case UP: {
				nodes = g.getNodesByYAxis(j);
				nodes.sort((a, b) -> -1 * Integer.compare(a.getIPos(), b.getIPos()));
				break;
			}
			case DOWN: {
				nodes = g.getNodesByYAxis(j);
				nodes.sort((a, b) -> 1 * Integer.compare(a.getIPos(), b.getIPos()));
				break;
			}

			case LEFT: {
				nodes = g.getNodesByXAxis(i);
				nodes.sort((a, b) -> -1 * Integer.compare(a.getJPos(), b.getJPos()));
				break;
			}
			case RIGHT: {
				nodes = g.getNodesByXAxis(i);
				nodes.sort((a, b) -> 1 * Integer.compare(a.getJPos(), b.getJPos()));
				break;
			}
		}

        int size = nodes.size();

        for (int k = 0; k < size; k++) {
			QuadLineNode first = nodes.get(k % size);
			QuadLineNode second = nodes.get((k + 1) % size);

            System.out.println("----------------------");
            System.out.println(first);
            System.out.println(second);
            System.out.println("----------------------");

			g.bindNodes(
					first,
					new GraphLabel(i, j, GraphLabel.Action.DIRECT_TRANSLATION),
					second);

			g.bindNodes(
					second,
					new GraphLabel(i, j, GraphLabel.Action.INDIRECT_TRANSLATION),
					first);
		}
    }

    @Override
    public void execute(QuadLineGraph g, UndoRedoModel undoRedo) {
        g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_TRANSLATION), undoRedo);
    }

}
