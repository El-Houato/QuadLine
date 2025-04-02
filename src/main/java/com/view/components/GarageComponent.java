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

		final int gap = 8;

		switch (k) {
			case 0:
			case 2: {
				// TOP
				g2d.setColor(Color.BLACK);

				int start, mid, end;

				start = x + gap + 5;
				mid = x + tileSize/2;
				end = x + tileSize - gap - 5;

				// Top lines
				g2d.drawLine(start, y - gap, mid - 0, y - gap); // Left line
				g2d.drawLine(mid + 0, y - gap, end, y - gap); // Right line

				// Bottom lines
				g2d.drawLine(start, y + gap, mid - 0, y + gap); // Left line
				g2d.drawLine(mid + 0, y + gap, end, y + gap); // Right line

				// GarageComponent.paintDots(g2d, x + tileSize/2, y - segHeight/4 + 1, false, type);
				return;
			}
			case 1:
			case 3: {
				// LEFT

				g2d.setColor(Color.BLACK);

				int start, mid, end;

				start = y + gap + 5;
				mid = y + tileSize/2;
				end = y + tileSize - gap - 5;

				// Left lines
				g2d.drawLine(x - gap, start, x - gap, mid - 0); // Top line
				g2d.drawLine(x - gap, mid + 0, x - gap, end); // Bottom line

				// Right lines
				g2d.drawLine(x + gap, start, x + gap, mid - 0); // Top line
				g2d.drawLine(x + gap, mid + 0, x + gap, end); // Bottom line

				// g2d.drawRect(x - segHeight/2, y - segHeight/2, segHeight, tileSize + segHeight);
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