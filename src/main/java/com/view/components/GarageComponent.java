package com.view.components;

import com.core.segments.SegmentType;
import com.core.tiles.TriangleTile;
import com.core.graph.QuadLineNode;

import java.awt.*;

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

		final int gap = 8;

		switch (k) {
			case 0:
			case 2: {
				// TOP & BOTTOM
				//g2d.setColor(Color.BLACK);

				int start, end;

				start = x + gap + 5;
				end = x + tileSize - gap - 5;

				g2d.drawLine(start, y + gap, end, y + gap); // Top line
				g2d.drawLine(start, y - gap, end, y - gap); // Bottom line

				GarageComponent.paintDots(g2d, (start + end)/2, y + gap, false, type); // Top dots
				GarageComponent.paintDots(g2d, (start + end)/2, y - gap, false, type); // Bottom dots
				return;
			}
			case 1:
			case 3: {
				// LEFT & RIGHT
				//g2d.setColor(Color.BLACK);

				int start, end;

				start = y + gap + 5;
				end = y + tileSize - gap - 5;

				g2d.drawLine(x - gap, start, x - gap, end); // Left line
				g2d.drawLine(x + gap, start, x + gap, end); // Right line

				GarageComponent.paintDots(g2d, x - gap, (end + start)/2, true, type); // Left dots
				GarageComponent.paintDots(g2d, x + gap, (end + start)/2, true, type); // Right dots
				return;
			}
		}
	}

	private static void paintSquare(Graphics2D g2d, int x, int y, boolean isVertical) {
		g2d.setColor(Color.WHITE);

		if (!isVertical) {
			g2d.drawLine(x - 2, y, x + 2, y);

			g2d.setColor(Color.BLACK);
			g2d.drawLine(x, y, x, y);
		} 

		if (isVertical) {
			g2d.drawLine(x, y - 2, x, y + 2);

			g2d.setColor(Color.BLACK);
			g2d.drawLine(x, y, x, y);
		}
	}

	private static void paintDots(Graphics2D g2d, int x, int y, boolean isVertical, SegmentType type) {
		g2d.setColor(Color.WHITE);
		switch (type) {
			case ONE: {
				GarageComponent.paintSquare(g2d, x, y, isVertical);
				return;
			}
			case TWO: {
				if (!isVertical) {
					GarageComponent.paintSquare(g2d, x - 2, y, false);
					GarageComponent.paintSquare(g2d, x + 2, y, false);
				} else {
					GarageComponent.paintSquare(g2d, x, y - 2, true);
					GarageComponent.paintSquare(g2d, x, y + 2, true);
				}
				return;
			}
			case THREE: {
				if (!isVertical) {
					GarageComponent.paintSquare(g2d, x - 4, y, false);
					GarageComponent.paintSquare(g2d, x, y, false);
					GarageComponent.paintSquare(g2d, x + 4, y, false);
				} else {
					GarageComponent.paintSquare(g2d, x, y - 4, true);
					GarageComponent.paintSquare(g2d, x, y, true);
					GarageComponent.paintSquare(g2d, x, y + 4, true);
				}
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