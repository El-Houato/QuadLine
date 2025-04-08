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

		System.out.println(type);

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
}