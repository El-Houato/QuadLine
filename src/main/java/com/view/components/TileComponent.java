package com.view.components;

import com.core.tiles.*;

import javax.swing.*;
import java.awt.*;

public class TileComponent {
	public static void paintComponent(Graphics2D g2d, int coordX, int coordY, int tileSize, Tile tile) {
	    g2d.setStroke(new BasicStroke(2));
	    g2d.drawRect(coordX, coordY, tileSize, tileSize);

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
		} else if(tile instanceof RotationTile){
	        RotationTile rotatableTile = (RotationTile) tile;
	        tileIcon = TileComponent.resizeImageIcon(rotatableTile.getIcon(), tileSize, tileSize);
	    }
		else {
	        tileIcon = TileComponent.resizeImageIcon(tile.getIcon(), tileSize, tileSize);
	    }

	    g2d.drawImage(
	        tileIcon.getImage(),
	        coordX + tileIcon.getIconWidth() + 5, coordY + tileIcon.getIconHeight() + 5,
	        tileIcon.getIconWidth(),
	        tileIcon.getIconHeight(),
	        tileIcon.getImageObserver()
	    );
	}

	private static ImageIcon resizeImageIcon(ImageIcon icon, int cellWidth, int cellHeight) {
		if (icon == null) return null;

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

	private static Color getFragileTileColor(FragileTile tile) {
		switch (tile.getUsesLeft()) {
			case 1: return Color.RED;
			case 2: return Color.ORANGE;
			case 3: return Color.YELLOW;
			case 4: return Color.GREEN;
			case 5: return Color.CYAN;
			case 6: return Color.BLUE;
			case 7: return Color.MAGENTA;
			default: return Color.WHITE;
		}
	}

	private static void drawTriangle(Graphics2D g2d, int coordX, int coordY, int tileSize, TriangleTile tile) {
		TriangleTile.Orientation orientation = tile.getOrientation();
	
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
