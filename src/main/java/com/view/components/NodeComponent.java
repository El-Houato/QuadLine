package com.view.components;

import com.core.graph.QuadLineNode;
import com.core.tiles.TriangleTile;

import java.awt.*;

public class NodeComponent {

	public static void paintComponent(
			Graphics2D g2d,
			int k,
			int horizontalLevelGap,
			int verticalLevelGap,
			QuadLineNode edge,
			int tileSize) {
		g2d.setColor(Color.RED);

		final int x = horizontalLevelGap + ((edge.getJPos() + 1) / 2) * tileSize;
		final int y = verticalLevelGap + ((edge.getIPos() + 1) / 2) * tileSize;
		final int r = 15;
		final int gap = r / 2;

		switch (k) {
			case 0: {
				// TOP
				g2d.fillOval(x + tileSize / 2 - gap, y - gap, r, r);
				return;
			}
			case 1: {
				// LEFT
				g2d.fillOval(x - gap, y + tileSize / 2 - gap, r, r);
				return;
			}
			case 2: {
				// BOTTOM
				g2d.fillOval(x + tileSize / 2 - gap, y - gap, r, r);
				return;
			}
			case 3: {
				// RIGHT
				g2d.fillOval(x - gap, y + tileSize / 2 - gap, r, r);
				return;
			}
		}
	}

	public static void paintTriangleNodeComponent(
			Graphics2D g2d,
			int k,
			int baseX,
			int baseY,
			int tileSize,
			TriangleTile.Orientation orientation) {

		g2d.setColor(Color.RED);
		final int r = 10;
		final int gap = r / 2;

		int centerX = baseX + tileSize / 2;
		int centerY = baseY + tileSize / 2;

		int x = 0, y = 0;

		if (orientation == TriangleTile.Orientation.UP) {
			switch (k) {
				case 0:
					x = baseX;
					y = baseY + tileSize;
					break; // bas-gauche
				case 1:
					x = baseX + tileSize;
					y = baseY + tileSize;
					break; // bas-droit
				case 2:
					x = baseX + tileSize / 2;
					y = baseY;
					break; // haut-centre
			}
		} else {
			switch (k) {
				case 0:
					x = baseX + tileSize / 2;
					y = baseY + tileSize;
					break; // bas-centre
				case 1:
					x = baseX + tileSize;
					y = baseY;
					break; // haut-droit
				case 2:
					x = baseX;
					y = baseY;
					break; // haut-gauche
			}
		}

		g2d.fillOval(x - gap, y - gap, r, r);
	}

}