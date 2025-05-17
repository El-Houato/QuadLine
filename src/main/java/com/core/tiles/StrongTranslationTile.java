package com.core.tiles;

import javax.swing.ImageIcon;

import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.core.graph.*;

import com.core.tiles.behaviour.Rotatable;

import com.view.ui.ImageLoader;

import java.util.ArrayList;

public class StrongTranslationTile extends Tile implements Rotatable {
	private Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public StrongTranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	public StrongTranslationTile(int i, int j, int sides) {
		this(i, j, sides, Tile.Direction.RIGHT);
	}

	// Getters
	public Tile.Direction getDirection() {
		return this.direction;
	}

	@Override
	public String getType() {
		String res = "";
		switch (this.direction) {
			case UP:
				res = "STRONG-TRANSLATION-UP";
				break;
			case DOWN:
				res = "STRONG-TRANSLATION-DOWN";
				break;
			case LEFT:
				res = "STRONG-TRANSLATION-LEFT";
				break;
			case RIGHT:
				res = "STRONG-TRANSLATION-RIGHT";
				break;
		}
		this.type = res;
		return res;
	}

	@Override
	public ImageIcon getIcon() {
		return ImageLoader.getImage(getType());
	}

	// Setters
	public void setDirection(Tile.Direction dir) {
		this.direction = dir;
	}

	// Strong translation tile logic
	@Override
	public void bind(QuadLineGraph g) {
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		ArrayList<QuadLineNode> sideNodes0 = null;
		ArrayList<QuadLineNode> nodes = null;
		ArrayList<QuadLineNode> sideNodes1 = null;
		switch (this.direction) {
			case UP: {
				sideNodes0 = g.getNodesByYAxis(j - 1); // Left
				nodes = g.getNodesByYAxis(j);
				sideNodes1 = g.getNodesByYAxis(j + 1); // Right

				sideNodes0.sort((a, b) -> -1 * Integer.compare(a.getIPos(), b.getIPos()));
				nodes.sort((a, b) -> -1 * Integer.compare(a.getIPos(), b.getIPos()));
				sideNodes1.sort((a, b) -> -1 * Integer.compare(a.getIPos(), b.getIPos()));

				break;
			}
			case DOWN: {
				sideNodes0 = g.getNodesByYAxis(j - 1); // Right
				nodes = g.getNodesByYAxis(j);
				sideNodes1 = g.getNodesByYAxis(j + 1); // Left

				sideNodes0.sort((a, b) -> 1 * Integer.compare(a.getIPos(), b.getIPos()));
				nodes.sort((a, b) -> 1 * Integer.compare(a.getIPos(), b.getIPos()));
				sideNodes1.sort((a, b) -> 1 * Integer.compare(a.getIPos(), b.getIPos()));

				break;
			}

			case LEFT: {
				sideNodes0 = g.getNodesByXAxis(i - 1); // Top
				nodes = g.getNodesByXAxis(i);
				sideNodes1 = g.getNodesByXAxis(i + 1); // Bottom

				sideNodes0.sort((a, b) -> -1 * Integer.compare(a.getJPos(), b.getJPos()));
				nodes.sort((a, b) -> -1 * Integer.compare(a.getJPos(), b.getJPos()));
				sideNodes1.sort((a, b) -> -1 * Integer.compare(a.getJPos(), b.getJPos()));

				break;
			}
			case RIGHT: {
				sideNodes0 = g.getNodesByXAxis(i - 1); // Bottom
				nodes = g.getNodesByXAxis(i);
				sideNodes1 = g.getNodesByXAxis(i + 1); // Top

				sideNodes0.sort((a, b) -> 1 * Integer.compare(a.getJPos(), b.getJPos()));
				nodes.sort((a, b) -> 1 * Integer.compare(a.getJPos(), b.getJPos()));
				sideNodes1.sort((a, b) -> 1 * Integer.compare(a.getJPos(), b.getJPos()));

				break;
			}
		}

		// Three loops for binding sides nodes and nodes
		// For middle nodes
		int size = nodes.size();
		for (int k = 0; k < size; k++) {
			QuadLineNode first = nodes.get(k % size);
			QuadLineNode second = nodes.get((k + 1) % size);

			g.bindNodes(
					first,
					new GraphLabel(i, j, GraphLabel.Action.DIRECT_STRONG_TRANSLATION),
					second);

			g.bindNodes(
					second,
					new GraphLabel(i, j, GraphLabel.Action.INDIRECT_STRONG_TRANSLATION),
					first);
		}

		// Side 0 (Left or Top)
		size = sideNodes0.size();
		for (int k = 0; k < size; k++) {
			QuadLineNode first = sideNodes0.get(k % size);
			QuadLineNode second = sideNodes0.get((k + 1) % size);

			g.bindNodes(
					first,
					new GraphLabel(i, j, GraphLabel.Action.DIRECT_STRONG_TRANSLATION),
					second);

			g.bindNodes(
					second,
					new GraphLabel(i, j, GraphLabel.Action.INDIRECT_STRONG_TRANSLATION),
					first);
		}

		// Side 1 (Right or Bottom)
		size = sideNodes1.size();
		for (int k = 0; k < size; k++) {
			QuadLineNode first = sideNodes1.get(k % size);
			QuadLineNode second = sideNodes1.get((k + 1) % size);

			g.bindNodes(
					first,
					new GraphLabel(i, j, GraphLabel.Action.DIRECT_STRONG_TRANSLATION),
					second);

			g.bindNodes(
					second,
					new GraphLabel(i, j, GraphLabel.Action.INDIRECT_STRONG_TRANSLATION),
					first);
		}
	}

	@Override
	public void execute(QuadLineGraph g) {
		g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_STRONG_TRANSLATION), true);
		SoundManager.playSoundEffect(SoundEffect.TRANSLATION_SOUND_EFFECT);
	}
}
