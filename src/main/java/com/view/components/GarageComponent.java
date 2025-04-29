package com.view.components;

import com.core.segments.SegmentType;
import com.core.tiles.TriangleTile;
import com.core.graph.QuadLineNode;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class GarageComponent {

	public static void paintComponent(
		Graphics2D g2d, 
		int k, 
		int horizontalLevelGap, 
		int verticalLevelGap,
		QuadLineNode edge,
		int tileSize,
		SegmentType type
	) {
		final int x = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize;
		final int y = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize;

		final int gap = 6;

		// Center calculus
		final int centerX = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize + tileSize / 2;
		final int centerY = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize + tileSize / 2;

		AffineTransform old = g2d.getTransform();

		int drawX = centerX - tileSize/2 - SegmentComponent.segHeight/2;
		int drawY = centerY - tileSize/2 - SegmentComponent.segHeight/2;

		switch (k) {
			default:
			case 0: { // TOP
				g2d.rotate(0, centerX, centerY);
				break;
			}
			case 1: { // LEFT
				g2d.rotate(-Math.PI / 2, centerX, centerY);
				break;
			}
			case 2: { // BOTTOM
				g2d.rotate(Math.PI, centerX, centerY);
				drawY += tileSize;

				break;
			}
			case 3: { // RIGHT
				g2d.rotate(Math.PI / 2, centerX, centerY);
				drawY += tileSize;

				break;
			}
		}

		g2d.setColor(Color.BLACK);
		g2d.drawLine(drawX + 2 * gap, drawY - gap + 2, drawX + tileSize - gap, drawY - gap + 2);
		g2d.drawLine(drawX + 2 * gap, drawY + 2 * gap + 3, drawX + tileSize - gap, drawY + 2 * gap + 3);

		GarageComponent.paintDots(g2d, drawX + (tileSize + gap )/2, drawY - gap + 2, type);
		GarageComponent.paintDots(g2d, drawX + (tileSize + gap )/2, drawY + 2 * gap + 3, type);

		// Restore transform
		g2d.setTransform(old);
	}

	private static void paintSquare(Graphics2D g2d, int x, int y) {
		g2d.setColor(Color.WHITE);

		g2d.drawLine(x - 2, y, x + 2, y);
		g2d.setColor(Color.BLACK);
		g2d.drawLine(x, y, x, y);
	}

	private static void paintDots(Graphics2D g2d, int x, int y, SegmentType type) {
		switch (type) {
			case TWO: {
				GarageComponent.paintSquare(g2d, x - 2, y);
				GarageComponent.paintSquare(g2d, x + 2, y);
				return;
			}
			case THREE: {
				GarageComponent.paintSquare(g2d, x - 4, y);
				GarageComponent.paintSquare(g2d, x + 4, y);
			}
			case ONE: {
				GarageComponent.paintSquare(g2d, x, y);
				return;
			}

			default: return;
		}
	}

	public static void paintTriangleGarageComponent(Graphics2D g2d, int k, int baseX, int baseY, int tileSize, TriangleTile.Orientation orientation, SegmentType type) {
		/*
		Point[] points = SegmentComponent.getTriangleSegmentPoints(k, baseX, baseY, tileSize, orientation);
		Point p1 = points[0];
		Point p2 = points[1];

		// Calculer vecteur orthogonal pour dessiner deux lignes parallèles
		double dx = p2.x - p1.x;
		double dy = p2.y - p1.y;
		double len = Math.sqrt(dx * dx + dy * dy);

		double offsetX = -dy / len * 4; // 4 px de décalage orthogonal
		double offsetY = dx / len * 4;

		Graphics2D gCopy = (Graphics2D) g2d.create();
		gCopy.setColor(Color.BLACK);

		// Dessiner les deux lignes parallèles
		gCopy.drawLine((int)(p1.x + offsetX), (int)(p1.y + offsetY), (int)(p2.x + offsetX), (int)(p2.y + offsetY));
		gCopy.drawLine((int)(p1.x - offsetX), (int)(p1.y - offsetY), (int)(p2.x - offsetX), (int)(p2.y - offsetY));

		// Dessiner les dots selon le type
		paintTriangleGarageDots(gCopy, p1, p2, type);

		gCopy.dispose();
		*/
	}

	private static void paintTriangleGarageDots(Graphics2D g2d, Point p1, Point p2, SegmentType type) {
		int dotSize = 4;
		int spacing = 6;

		g2d.setColor(Color.WHITE);

		int n = switch (type) {
			case ONE -> 1;
			case TWO -> 2;
			case THREE -> 3;
			default -> 0;
		};

		for (int i = 0; i < n; i++) {
			double t = 0.5;
			if (n == 2) t = (i == 0) ? 0.35 : 0.65;
			else if (n == 3) t = (i == 0) ? 0.25 : (i == 1) ? 0.5 : 0.75;

			int x = (int) (p1.x + t * (p2.x - p1.x));
			int y = (int) (p1.y + t * (p2.y - p1.y));

			g2d.fillOval(x - dotSize / 2, y - dotSize / 2, dotSize, dotSize);
		}
	}
}