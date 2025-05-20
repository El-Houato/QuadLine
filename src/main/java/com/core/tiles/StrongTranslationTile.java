package com.core.tiles;

import javax.swing.ImageIcon;

import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.core.graph.*;
import com.core.tiles.behaviour.Rotatable;
import com.view.ui.ImageLoader;

import java.util.ArrayList;
/**
 * Represents a strong translation tile in the game grid.
 * <p>
 * A <b>StrongTranslationTile</b> is a special tile that, when activated, applies a strong translation
 * action to the segments in the grid. The direction of the translation is determined by the
 * {@link Tile.Direction} provided at construction (UP, DOWN, LEFT, RIGHT).
 * </p>
 * <ul>
 *   <li>Each direction determines how the tile binds its nodes to the graph and how the translation propagates.</li>
 *   <li>The tile can be drawn with a specific icon depending on its direction.</li>
 *   <li>When executed, the tile triggers a strong translation action and plays a sound effect.</li>
 * </ul>
 * 
 * <h3>Usage Example:</h3>
 * <pre>
 * StrongTranslationTile tile = new StrongTranslationTile(2, 3, 4, Tile.Direction.UP);
 * tile.execute(graph);
 * </pre>
 * 
 * <h3>Methods:</h3>
 * <ul>
 *   <li>{@link #getDirection()} : Returns the direction of the tile.</li>
 *   <li>{@link #getType()} : Returns a string representing the type and direction of the tile.</li>
 *   <li>{@link #getIcon()} : Returns the icon associated with the tile's direction.</li>
 *   <li>{@link #bind(QuadLineGraph)} : Binds the tile's nodes to the graph according to its direction.</li>
 *   <li>{@link #execute(QuadLineGraph)} : Executes the strong translation action and plays a sound.</li>
 * </ul>
 * 
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @since 2025-03-22
 */
public class StrongTranslationTile extends Tile implements Rotatable {

	private Direction direction;

	/**
     * Constructs a StrongTranslationTile with the specified position, number of sides, and direction.
     *
     * @param i        The row index of the tile.
     * @param j        The column index of the tile.
     * @param sides    The number of sides for the tile.
     * @param dir      The direction of the translation (UP, DOWN, LEFT, RIGHT).
     */
	public StrongTranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	/**
     * Constructs a StrongTranslationTile with the specified position, number of sides, and direction.
     *
     * @param i        The row index of the tile.
     * @param j        The column index of the tile.
     * @param sides    The number of sides for the tile.
     */
	public StrongTranslationTile(int i, int j, int sides) {
		super(i, j, sides);

		this.direction = Direction.RIGHT;
	}

	/**
     * Returns the direction of the tile.
     *
     * @return The direction (UP, DOWN, LEFT, or RIGHT).
     */
	public Tile.Direction getDirection() {
		return this.direction;
	}

	/**
	 * Sets the direction of the tile.
	 *
	 * @param dir The new direction (UP, DOWN, LEFT, or RIGHT).
	 */
	@Override
	public void setDirection(Direction dir) {
		this.direction = dir;
	}

	/**
     * Returns a string representing the type and direction of the tile.
     *
     * @return The type string (e.g., "STRONG-TRANSLATION-UP").
     */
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

	/**
     * Returns the icon associated with the tile's direction.
     *
     * @return The ImageIcon for this tile.
     */
	@Override
	public ImageIcon getIcon() {
		return ImageLoader.getImage(getType());
	}

	/**
     * Binds the tile's nodes to the graph according to its direction.
     * This determines how the strong translation action will propagate in the grid.
     *
     * @param g The QuadLineGraph to bind nodes to.
     */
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

	/**
     * Executes the strong translation action on the graph at this tile's position and plays a sound effect.
     *
     * @param g The QuadLineGraph on which to execute the action.
     */
	@Override
	public void execute(QuadLineGraph g) {
		g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_STRONG_TRANSLATION), true);
		SoundManager.playSoundEffect(SoundEffect.TRANSLATION_SOUND_EFFECT);
	}
}