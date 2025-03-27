package com.view.components;

import com.core.segments.SegmentType;
import com.core.graph.QuadLineNode;

import javax.swing.*;
import java.awt.*;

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

		switch (k) {
			case 0: {
				// TOP
				g2d.setColor(Color.RED);
				g2d.fillRect(x - segHeight/2, y - segHeight/2, tileSize + segHeight, segHeight);

				g2d.setColor(Color.BLACK);
				g2d.drawRect(x - segHeight/2, y - segHeight/2, tileSize + segHeight, segHeight);
				// GarageComponent.paintDots(g2d, x + tileSize/2, y - segHeight/4 + 1, false, type);
				return;
			}
			case 1: {
				// LEFT
				g2d.setColor(Color.RED);
				g2d.fillRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);

				g2d.setColor(Color.BLACK);
				g2d.drawRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);
				// GarageComponent.paintDots(g2d, x + segHeight/4 - 3, y + tileSize/2, true, type);
				return;
			}
			case 2: {
				// BOTTOM
				g2d.setColor(Color.RED);
				g2d.fillRect(x - segHeight/2, y - segHeight + segHeight/2, tileSize + segHeight, segHeight);

				g2d.setColor(Color.BLACK);
				g2d.drawRect(x - segHeight/2, y - segHeight + segHeight/2, tileSize + segHeight, segHeight);
				// GarageComponent.paintDots(g2d, x + tileSize/2, y - segHeight/4 + 1, false, type);
				return;
			}
			case 3: {
				// RIGHT
				g2d.setColor(Color.RED);
				g2d.fillRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);

				g2d.setColor(Color.BLACK);
				g2d.drawRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);
				// GarageComponent.paintDots(g2d, x + segHeight/4 - 3, y + tileSize/2, true, type);
				return;
			}
		}
	}

	private static void paintSquare(Graphics2D g2d, int x, int y) {
		g2d.setColor(Color.WHITE);
		g2d.fillRect(x - segHeight/4, y - segHeight/4, segHeight/2, segHeight/2);
	}

	private static void paintDots(Graphics2D g2d, int x, int y, boolean isVertical, SegmentType type) {
		g2d.setColor(Color.WHITE);

		switch (type) {
			case ONE: {
				GarageComponent.paintSquare(g2d, x, y);
				return;
			}
			case TWO: {
				if (!isVertical) {
					GarageComponent.paintSquare(g2d, x - segHeight/2, y);
					GarageComponent.paintSquare(g2d, x + segHeight/2, y);
				} else {
					GarageComponent.paintSquare(g2d, x, y - segHeight/2);
					GarageComponent.paintSquare(g2d, x, y + segHeight/2);
				}
				return;
			}
			case THREE: {
				if (!isVertical) {
					GarageComponent.paintSquare(g2d, x - segHeight, y);
					GarageComponent.paintSquare(g2d, x, y);
					GarageComponent.paintSquare(g2d, x + segHeight, y);
				} else {
					GarageComponent.paintSquare(g2d, x, y - segHeight);
					GarageComponent.paintSquare(g2d, x, y);
					GarageComponent.paintSquare(g2d, x, y + segHeight);
				}
				return;
			}

			default: return;
		}
	}
}