package com.view.components;

import com.core.tiles.Tile;
import com.core.tiles.TriangleTile;

import javax.swing.*;
import java.awt.*;

public class TileComponent {
	public static void paintComponent(Graphics2D g2d, int coordX, int coordY, int tileSize, Tile tile) {
		g2d.setColor(Color.BLACK);
		g2d.setStroke(new BasicStroke(2));


		if (tile instanceof TriangleTile) {  // Par exemple, tile.isTriangle() vérifie si c'est une tuile triangulaire
			// Dessiner le triangle en fonction de l'orientation
			drawTriangle(g2d, coordX, coordY, tileSize, (TriangleTile)tile);
		} else {
			// Dessiner un carré
			g2d.drawRect(coordX, coordY, tileSize, tileSize);
		}

		ImageIcon tileIcon = TileComponent.resizeImageIcon(tile.getIcon(), tileSize, tileSize);

		g2d.drawImage(
			tileIcon.getImage(),
			coordX + tileIcon.getIconWidth() + 5, coordY + tileIcon.getIconHeight() + 5,
			tileIcon.getIconWidth(), tileIcon.getIconHeight(),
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
	
		// Optionnel : Dessiner la bordure du triangle
		g2d.setColor(Color.BLACK);
		g2d.drawPolygon(xPoints, yPoints, 3);
	}
}