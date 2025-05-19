package com.view.components;

import java.awt.Color;
import java.awt.Graphics2D;

import com.core.graph.QuadLineNode;
import com.core.tiles.TriangleTile;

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

		int x = 0, y = 0;

		if (orientation == TriangleTile.Orientation.UP) {
			// Points des coins du triangle
			int topX = baseX + tileSize / 2;
			int topY = baseY;
			int leftX = baseX;
			int leftY = baseY + tileSize;
			int rightX = baseX + tileSize;
			int rightY = baseY + tileSize;

			switch (k) {
				case 0: // gauche
					x = (leftX + topX) / 2;
					y = (leftY + topY) / 2;
					break;
				case 1: // droite
					x = (rightX + topX) / 2;
					y = (rightY + topY) / 2;
					break;
				case 2: // base
					x = (leftX + rightX) / 2;
					y = leftY;
					break;
			}
		} else {
			// Orientation.DOWN
			int bottomX = baseX + tileSize / 2;
			int bottomY = baseY + tileSize;
			int leftX = baseX;
			int leftY = baseY;
			int rightX = baseX + tileSize;
			int rightY = baseY;

			switch (k) {
				case 0: // base (haut)
					x = (leftX + rightX) / 2;
					y = leftY;
					break;
				case 1: // droite
					x = (rightX + bottomX) / 2;
					y = (rightY + bottomY) / 2;
					break;
				case 2: // gauche
					x = (leftX + bottomX) / 2;
					y = (leftY + bottomY) / 2;
					break;
			}
		}

		g2d.fillOval(x - gap, y - gap, r, r);
	}

}