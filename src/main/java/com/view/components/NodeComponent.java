package com.view.components;

import com.core.segments.SegmentType;
import com.core.graph.QuadLineNode;

import javax.swing.*;
import java.awt.*;

public class NodeComponent {
	private static int segHeight = 10;

	public static void paintComponent(
		Graphics2D g2d, 
		int k, 
		int horizontalLevelGap, 
		int verticalLevelGap,
		QuadLineNode edge,
		int tileSize
	) {
		g2d.setColor(Color.MAGENTA);

		final int x = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize;
		final int y = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize;
		final int r = 15;
		final int gap = r/2;

		switch (k) {
			case 0: {
				// TOP
				g2d.setColor(Color.MAGENTA);
				g2d.fillOval(x + tileSize/2 - gap, y - gap, r, r);
				return;
			}
			case 1: {
				// LEFT
				g2d.setColor(Color.RED);
				g2d.fillOval(x + tileSize - gap, y + tileSize/2 - gap, r, r);
				return;
			}
			case 2: {
				// BOTTOM
				g2d.setColor(Color.GREEN);
				g2d.fillOval(x + tileSize/2 - gap, y - gap, r, r);
				return;
			}
			case 3: {
				// RIGHT
				g2d.setColor(Color.BLUE);
				g2d.fillOval(x - gap, y + tileSize/2 - gap, r, r);
				return;
			}
		}
	}
}