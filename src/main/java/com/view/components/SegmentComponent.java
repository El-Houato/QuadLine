package com.view.components;

import com.core.segments.*;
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
}
