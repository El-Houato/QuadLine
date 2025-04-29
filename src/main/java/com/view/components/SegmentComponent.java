package com.view.components;

import com.core.segments.*;
import com.core.tiles.TriangleTile;
import com.core.graph.QuadLineNode;

import java.awt.*;

public class SegmentComponent {
	private static int segHeight = 11;

	public static void paintComponent(
		Graphics2D g2d, 
		int k, 
		int horizontalLevelGap, 
		int verticalLevelGap,
		QuadLineNode edge,
		int tileSize,
		Segment segment
	) {
		// g2d.setColor(Color.BLACK);

		final int x = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize;
		final int y = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize;

		final SegmentType type = segment.getType();

		switch (k) {
			case 0: {
				// TOP
				g2d.fillRect(x - segHeight/2, y - segHeight/2, tileSize + segHeight, segHeight);

				if (segment.isHeavy()) {
					g2d.setColor(Color.WHITE);
					g2d.fillRect(x, y - segHeight/8 + 1, tileSize, segHeight/4);
				}

				SegmentComponent.paintDots(g2d, x + tileSize/2, y - segHeight/4 + 1, false, type);
				
				return;
			}
			case 1: {
				// LEFT
				g2d.fillRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);
				
				if (segment.isHeavy()) {
					g2d.setColor(Color.WHITE);
					g2d.fillRect(x - segHeight/8, y, segHeight/4, tileSize);
				}

				SegmentComponent.paintDots(g2d, x + segHeight/4 - 3, y + tileSize/2, true, type);
				return;
			}
			case 2: {
				// BOTTOM
				g2d.fillRect(x - segHeight/2, y - segHeight + segHeight/2, tileSize + segHeight, segHeight);

				if (segment.isHeavy()) {
					g2d.setColor(Color.WHITE);
					g2d.fillRect(x, y - segHeight/8, tileSize, segHeight/4);
				}

				SegmentComponent.paintDots(g2d, x + tileSize/2, y - segHeight/4, false, type);
				return;
			}
			case 3: {
				// RIGHT
				g2d.fillRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);

				if (segment.isHeavy()) {
					g2d.setColor(Color.WHITE);
					g2d.fillRect(x - segHeight/8, y, segHeight/4, tileSize);
				}

				SegmentComponent.paintDots(g2d, x + segHeight/4 - 3, y + tileSize/2, true, type);
				return;
			}
		}
	}

	private static void paintSquare(Graphics2D g2d, int x, int y, boolean isVertical) {
		g2d.setColor(Color.BLACK);

		if (!isVertical) {
			// Display black square behind to hide segment "heavyness" white line
			g2d.fillRect(
				x - 2 * segHeight/4 - 1,
				y - segHeight/2 + 2,
				segHeight + 2,
				segHeight - 1
			);


			g2d.setColor(Color.WHITE);
			g2d.fillRect(x - segHeight/4, y - segHeight/4 + 1, segHeight/2, segHeight/2);
		} 

		if (isVertical) {
			// Display black square behind to hide segment "heavyness" white line
			g2d.fillRect(
				x - 2 * segHeight/4 + 1,
				y - segHeight/2 + 1,
				segHeight,
				segHeight + 1
			);

			g2d.setColor(Color.WHITE);
			g2d.fillRect(x - segHeight/4 + 1, y - segHeight/4 + 2, segHeight/2, segHeight/2);
		}
	}

	private static void paintDots(Graphics2D g2d, int x, int y, boolean isVertical, SegmentType type) {
		g2d.setColor(Color.WHITE);

		switch (type) {
			case ONE: {
				SegmentComponent.paintSquare(g2d, x, y, isVertical);
				return;
			}
			case TWO: {
				if (!isVertical) {
					SegmentComponent.paintSquare(g2d, x - segHeight/2, y, isVertical);
					SegmentComponent.paintSquare(g2d, x + segHeight/2, y, isVertical);
				} else {
					SegmentComponent.paintSquare(g2d, x, y - segHeight/2, isVertical);
					SegmentComponent.paintSquare(g2d, x, y + segHeight/2, isVertical);
				}
				return;
			}
			case THREE: {
				if (!isVertical) {
					SegmentComponent.paintSquare(g2d, x - segHeight, y, isVertical);
					SegmentComponent.paintSquare(g2d, x, y, isVertical);
					SegmentComponent.paintSquare(g2d, x + segHeight, y, isVertical);
				} else {
					SegmentComponent.paintSquare(g2d, x, y - segHeight, isVertical);
					SegmentComponent.paintSquare(g2d, x, y, isVertical);
					SegmentComponent.paintSquare(g2d, x, y + segHeight, isVertical);
				}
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