package com.view.components;

import com.core.segments.*;
import com.core.tiles.TriangleTile;
import com.core.graph.QuadLineNode;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class SegmentComponent {
	public static final int segHeight = 12;

	public static void paintComponent(
		Graphics2D g2d, 
		int k, 
		int horizontalLevelGap, 
		int verticalLevelGap,
		QuadLineNode edge,
		int tileSize,
		Segment segment
	) {
		final int segLength = tileSize + segHeight;

		// Center calculus
		final int centerX = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize + tileSize / 2;
		final int centerY = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize + tileSize / 2;

		AffineTransform old = g2d.getTransform();

		int drawX = centerX - tileSize/2 - segHeight/2;
		int drawY = centerY - tileSize/2 - segHeight/2;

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

		Color oldColor = g2d.getColor();

		g2d.fillRect(
			drawX,
			drawY,
			segLength,
			segHeight
		);

		if (segment.isHeavy()) {
			g2d.setColor(Color.WHITE);

			g2d.fillRect(
				drawX + segHeight,
				drawY + 3 * segHeight/8,
				segLength - 2 * segHeight,
				2 * segHeight/8
			);
		}

		g2d.setColor(oldColor);
		SegmentComponent.paintDots(
			g2d,
			drawX + tileSize/2,
			drawY,
			segment.getType(),
			oldColor
		);

		// Restore transform
		g2d.setTransform(old);
	}

	private static void paintSquare(Graphics2D g2d, int x, int y) {
		g2d.setColor(Color.BLACK);
		g2d.fillRect(
			x,
			y,
			segHeight,
			segHeight
		);

		g2d.setColor(Color.WHITE);
		g2d.fillRect(
			x + segHeight/4,
			y + segHeight/4,
			segHeight/2,
			segHeight/2
		);
	}

	private static void paintDots(Graphics2D g2d, int x, int y, SegmentType type, Color color) {
		switch (type) {
			case TWO: {
				SegmentComponent.paintSquare(g2d, x - segHeight/2, y);
				SegmentComponent.paintSquare(g2d, x + segHeight/2, y);
				return;
			}
			case THREE: {
				SegmentComponent.paintSquare(g2d, x - segHeight, y);
				SegmentComponent.paintSquare(g2d, x + segHeight, y);
			}
			case ONE: {
				SegmentComponent.paintSquare(g2d, x, y);
				return;
			}

			default: return;
		}
	}

	public static void paintTriangleSegmentComponent(Graphics2D g2d, int k, int baseX, int baseY, int tileSize, TriangleTile.Orientation orientation, Segment segment) {
		g2d.setColor(Color.BLACK);
		int x1 = 0, y1 = 0, x2 = 0, y2 = 0;

		if (orientation == TriangleTile.Orientation.UP) {
			switch (k) {
				case 0: // gauche
					x1 = baseX;
					y1 = baseY + tileSize;
					x2 = baseX + tileSize / 2;
					y2 = baseY;
					break;
				case 1: // base
					x1 = baseX;
					y1 = baseY + tileSize;
					x2 = baseX + tileSize;
					y2 = baseY + tileSize;
					break;
				case 2: // droit
					x1 = baseX + tileSize;
					y1 = baseY + tileSize;
					x2 = baseX + tileSize / 2;
					y2 = baseY;
					break;
				default:
					return;
			}
		} else {
			switch (k) {
				// case 0: // gauche
				// 	x1 = baseX + tileSize / 2;
				// 	y1 = baseY + tileSize;
				// 	x2 = baseX;
				// 	y2 = baseY;
				// 	break;
				case 0: // gauche
					x1 = baseX - tileSize / 2;
					y1 = baseY + 2 * tileSize;

					x2 = baseX - tileSize;
					y2 = baseY + tileSize;
					break;
				case 1: // droit
					x1 = baseX - tileSize / 2;
					y1 = baseY + 2 * tileSize;

					x2 = baseX;
					y2 = baseY + tileSize;
					break;
				case 2: // base
					x1 = baseX;
					y1 = baseY;
					x2 = baseX + tileSize;
					y2 = baseY;
					break;
				default:
					return;
			}
		}

		// Dessiner un segment entre x1,y1 et x2,y2
		Graphics2D gCopy = (Graphics2D) g2d.create();
		gCopy.setStroke(new BasicStroke(segHeight));
		gCopy.drawLine(x1, y1, x2, y2);

		// Dessiner les points comme dans paintDots si besoin
		if (segment.getType() != SegmentType.ZERO) {
			// (facultatif) on peut adapter `paintDots` à une version diagonale
		}

		gCopy.dispose();
	}

	public static Point[] getTriangleSegmentPoints(int k, int baseX, int baseY, int tileSize, TriangleTile.Orientation orientation) {
		Point p1 = new Point();
		Point p2 = new Point();
	
		if (orientation == TriangleTile.Orientation.UP) {
			switch (k) {
				case 0: // bas-gauche
					p1.setLocation(baseX, baseY + tileSize);
					p2.setLocation(baseX + tileSize / 2, baseY);
					break;
				case 1: // bas-droit
					p1.setLocation(baseX + tileSize, baseY + tileSize);
					p2.setLocation(baseX + tileSize / 2, baseY);
					break;
				case 2: // base
					p1.setLocation(baseX, baseY + tileSize);
					p2.setLocation(baseX + tileSize, baseY + tileSize);
					break;
			}
		} else {
			switch (k) {
				case 0: // base
					p1.setLocation(baseX + tileSize / 2, baseY + tileSize);
					p2.setLocation(baseX, baseY);
					break;
				case 1: // haut-droit
					p1.setLocation(baseX + tileSize, baseY);
					p2.setLocation(baseX + tileSize / 2, baseY + tileSize);
					break;
				case 2: // haut-gauche
					p1.setLocation(baseX, baseY);
					p2.setLocation(baseX + tileSize, baseY);
					break;
			}
		}
	
		return new Point[]{p1, p2};
	}
	

}