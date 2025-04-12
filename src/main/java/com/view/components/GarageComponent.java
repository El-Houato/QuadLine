package com.view.components;

import com.core.segments.SegmentType;
import com.core.graph.QuadLineNode;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class GarageComponent {
	private static int segHeight = 10;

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

		g2d.setColor(Color.BLACK);
		g2d.drawLine(drawX + 2 * gap, drawY - gap + 2, drawX + tileSize - gap, drawY - gap + 2);
		g2d.drawLine(drawX + 2 * gap, drawY + 2 * gap + 3, drawX + tileSize - gap, drawY + 2 * gap + 3);

		GarageComponent.paintDots(g2d, drawX + (tileSize + gap )/2, drawY - gap + 2, SegmentType.THREE);
		GarageComponent.paintDots(g2d, drawX + (tileSize + gap )/2, drawY + 2 * gap + 3, SegmentType.THREE);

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
}