package com.view.components;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Color;

import javax.swing.ImageIcon;

import com.core.tiles.ChameleonTile;
import com.core.tiles.FragileTile;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;
import com.core.tiles.TriangleTile;
import com.core.tiles.TriangleTile.Orientation;

/**
 * Utility class for rendering tiles in the game grid.
 * <p>
 * The <b>TileComponent</b> provides static methods to draw different types of
 * tiles,
 * including fragile tiles and triangle tiles, with appropriate colors and
 * icons.
 * It also handles resizing icons to fit within a tile and drawing custom
 * shapes.
 * </p>
 * <ul>
 * <li>Draws tiles with their icons and special backgrounds (e.g., fragile
 * tiles).</li>
 * <li>Draws triangle tiles with orientation-aware polygons.</li>
 * <li>Resizes icons to fit within the tile area.</li>
 * <li>Provides color logic for fragile tiles based on their remaining
 * uses.</li>
 * </ul>
 *
 * <h3>Usage Example:</h3>
 * 
 * <pre>
 * TileComponent.paintComponent(g2d, x, y, tileSize, tile);
 * </pre>
 *
 * <h3>Methods:</h3>
 * <ul>
 * <li>{@link #paintComponent(Graphics2D, int, int, int, Tile)} : Draws the tile
 * at the specified position.</li>
 * <li>{@link #resizeImageIcon(ImageIcon, int, int)} : Resizes an icon to fit
 * within the tile.</li>
 * <li>{@link #FragileTileColor(FragileTile)} : Returns the color for a fragile
 * tile based on its uses left.</li>
 * <li>{@link #drawTriangle(Graphics2D, int, int, int, TriangleTile)} : Draws a
 * triangle tile with the correct orientation.</li>
 * </ul>
 * 
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @author Marc YOUNAN
 * @author Sarah El MAHBOUB
 * 
 */
public class TileComponent {

	/**
	 * Draws the given tile at the specified position and size.
	 * Handles special rendering for fragile and triangle tiles, and draws the
	 * tile's icon.
	 *
	 * @param g2d      The graphics context.
	 * @param coordX   The X coordinate of the tile's top-left corner.
	 * @param coordY   The Y coordinate of the tile's top-left corner.
	 * @param tileSize The size of the tile (width and height).
	 * @param tile     The tile to draw.
	 */
	public static void paintComponent(Graphics2D g2d, int coordX, int coordY, int tileSize, Tile tile) {
		g2d.setStroke(new BasicStroke(2));
		if (tile instanceof TriangleTile) {
			drawTriangle(g2d, coordX, coordY, tileSize, (TriangleTile) tile);
		} else {
			g2d.drawRect(coordX, coordY, tileSize, tileSize);
		}

		ImageIcon tileIcon;
		if (tile instanceof ChameleonTile) {
			ChameleonTile chameleonTile = (ChameleonTile) tile;
			if (chameleonTile.getCurrentTile() instanceof RotationTile) {
				tileIcon = TileComponent.resizeImageIcon(chameleonTile.getCurrentTile().getIcon(), tileSize, tileSize);
			} else {
				tileIcon = TileComponent.resizeImageIcon(chameleonTile.getIcon(), tileSize, tileSize);
			}
		} else if (tile instanceof FragileTile) {
			FragileTile fragileTile = (FragileTile) tile;

			g2d.setColor(getFragileTileColor(fragileTile));

			tileIcon = TileComponent.resizeImageIcon(fragileTile.getIcon(), tileSize, tileSize);
		} else if (tile instanceof RotationTile) {
			RotationTile rotatableTile = (RotationTile) tile;
			tileIcon = TileComponent.resizeImageIcon(rotatableTile.getIcon(), tileSize, tileSize);
		} else {
			tileIcon = TileComponent.resizeImageIcon(tile.getIcon(), tileSize, tileSize);
		}

		g2d.drawImage(
				tileIcon.getImage(),
				coordX + tileIcon.getIconWidth() + 5, coordY + tileIcon.getIconHeight() + 5,
				tileIcon.getIconWidth(),
				tileIcon.getIconHeight(),
				tileIcon.getImageObserver());
	}

	/**
	 * Resizes the given ImageIcon to fit within the specified cell width and
	 * height.
	 *
	 * @param icon       The icon to resize.
	 * @param cellWidth  The width of the cell.
	 * @param cellHeight The height of the cell.
	 * @return The resized ImageIcon, or the original if resizing is not possible.
	 */
	private static ImageIcon resizeImageIcon(ImageIcon icon, int cellWidth, int cellHeight) {
		if (icon == null)
			return null;

		int imgWidth = icon.getIconWidth();
		int imgHeight = icon.getIconHeight();

		int maxWidth = (int) (cellWidth * 0.3);
		int maxHeight = (int) (cellHeight * 0.3);

		double widthRatio = (double) maxWidth / imgWidth;
		double heightRatio = (double) maxHeight / imgHeight;
		double scaleFactor = Math.min(widthRatio, heightRatio);

		int newWidth = (int) (imgWidth * scaleFactor);
		int newHeight = (int) (imgHeight * scaleFactor);

		if (newWidth <= 0 || newHeight <= 0) {
			return icon;
		}

		Image image = icon.getImage();
		Image resizedImage = image.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
		return new ImageIcon(resizedImage);
	}

	/**
	 * Returns the color to use for a fragile tile, based on its remaining uses.
	 *
	 * @param tile The fragile tile.
	 * @return The color corresponding to the number of uses left.
	 */
	private static Color getFragileTileColor(FragileTile tile) {
		switch (tile.getUsesLeft()) {
			case 1:
				return Color.RED;
			case 2:
				return Color.ORANGE;
			case 3:
				return Color.YELLOW;
			case 4:
				return Color.GREEN;
			case 5:
				return Color.CYAN;
			case 6:
				return Color.BLUE;
			case 7:
				return Color.MAGENTA;
			default:
				return Color.WHITE;
		}
	}

	/**
	 * Draws a triangle tile with the correct orientation.
	 *
	 * @param g2d      The graphics context.
	 * @param coordX   The X coordinate of the tile's top-left corner.
	 * @param coordY   The Y coordinate of the tile's top-left corner.
	 * @param tileSize The size of the tile.
	 * @param tile     The triangle tile to draw.
	 */
	@SuppressWarnings("unused")
	private static void drawTriangle(Graphics2D g2d, int coordX, int coordY, int tileSize, TriangleTile tile) {
		Orientation orientation = tile.getOrientation();

		int[] xPoints = new int[3];
		int[] yPoints = new int[3];

		// Si l'orientation est vers le haut
		if (orientation == TriangleTile.Orientation.UP) {
			xPoints[0] = coordX + tileSize / 2;
			yPoints[0] = coordY;

			xPoints[1] = coordX;
			yPoints[1] = coordY + tileSize;

			xPoints[2] = coordX + tileSize;
			yPoints[2] = coordY + tileSize;
		} else if (orientation == TriangleTile.Orientation.DOWN) {
			// Si l'orientation est vers le bas
			xPoints[0] = coordX + tileSize / 2;
			yPoints[0] = coordY + tileSize;

			xPoints[1] = coordX;
			yPoints[1] = coordY;

			xPoints[2] = coordX + tileSize;
			yPoints[2] = coordY;
		}

		g2d.setColor(Color.BLACK);
		g2d.drawPolygon(xPoints, yPoints, 3);
	}
}
