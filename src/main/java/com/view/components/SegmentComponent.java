package com.view.components;

import com.core.segments.*;
import com.core.graph.QuadLineNode;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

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

		g2d.setColor(Color.BLACK);
		g2d.fillRect(drawX, drawY, segLength, segHeight);

		// segment.isHeavy()

		if (true) {
			g2d.setColor(Color.WHITE);
			g2d.fillRect(drawX + segHeight, drawY + 3 * segHeight/8, segLength - 2 * segHeight, 2 * segHeight/8);
		}

		// segment.getType()
		SegmentComponent.paintDots(g2d, centerX, centerY, k % 2 != 0, SegmentType.ONE);

		// Restauration
		g2d.setTransform(old);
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
}