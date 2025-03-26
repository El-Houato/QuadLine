package com.view.components;

import com.core.graph.QuadLineNode;

import javax.swing.*;
import java.awt.*;

public class SegmentComponent {
	public static void paintComponent(Graphics2D g2d, int k, int horizontalLevelGap, int verticalLevelGap, QuadLineNode edge, int tileSize) {
		g2d.setColor(Color.BLACK);

		final int x = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize;
		final int y = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize;

		int xcoord = 0;
		int ycoord = 0;
		int width = 0;
		int height = 0;

		final int segHeight = 8;

		switch (k) {
			case 0: {
				// TOP
				g2d.fillRect(x - 4, y - 4, tileSize + 8, segHeight);
				break;
			}
			case 1: {
				// LEFT
				g2d.fillRect(x - 4, y - 4, segHeight, tileSize + 8);
				break;
			}
			case 2: {
				// BOTTOM
				g2d.fillRect(x - 4, y - segHeight + 4, tileSize + 8, segHeight);
				break;
			}
			case 3: {
				// RIGHT
				g2d.fillRect(x - 4, y - 4, segHeight, tileSize + 8);
				break;
			}
		}
	}
}