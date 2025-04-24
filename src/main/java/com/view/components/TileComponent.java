package com.view.components;

import com.core.tiles.FragileTile;
import com.core.tiles.Tile;

import javax.swing.*;
import java.awt.*;

public class TileComponent {
	public static void paintComponent(Graphics2D g2d, int coordX, int coordY, int tileSize, Tile tile) {
		if (tile instanceof FragileTile) {
			g2d.setColor(FragileTileColor((FragileTile)tile));
			g2d.fillRect(coordX, coordY, tileSize, tileSize);
		}

		g2d.setColor(Color.WHITE);
		g2d.setStroke(new BasicStroke(2));
		g2d.drawRect(
			coordX,
			coordY,
			tileSize,
			tileSize
		);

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

	private static Color FragileTileColor(FragileTile tile) {
		Color res = Color.WHITE;
		switch (tile.getUsesLeft()) {
			case 1: 
				res = Color.RED;
				break;
			case 2: 
				res = Color.ORANGE;
				break;
			case 3: 
				res = Color.YELLOW;
				break;
			case 4: 
				res = Color.GREEN;
				break;
			case 5: 
				res = Color.CYAN;
				break;
			case 6: 
				res = Color.BLUE;
				break;
			case 7: 
				res = Color.MAGENTA;
				break;
		}
		return res;
	}
}