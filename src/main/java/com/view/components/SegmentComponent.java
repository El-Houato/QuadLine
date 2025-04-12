package com.view.components;

import com.core.segments.*;
import com.core.graph.QuadLineNode;

import javax.swing.*;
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
}