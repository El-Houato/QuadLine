package com.core.tiles;

import com.core.graph.*;

public class TranslationTile extends Tile {
	private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public TranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	// Getters
	public Tile.Direction getDirection() {
		return this.direction;
	}

	@Override
	public void bind(Graph g) {

		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		int vOffset = 0;
		int hOffset = 0;

		Node node = null;
		
		if (this.direction == Tile.Direction.UP) {
			vOffset = 2;
			node = this.nodes.get(2);
			//System.out.println("up");
		}

		if (this.direction == Tile.Direction.DOWN) {
			vOffset = -2;
			node = this.nodes.get(0);
			//System.out.println("down");
		}

		if (this.direction == Tile.Direction.RIGHT) {
			hOffset = -2;
			node = this.nodes.get(1);
			//System.out.println("right");
		}

		if (this.direction == Tile.Direction.LEFT) {
			hOffset = 2;
			node = this.nodes.get(3);
			// System.out.println("left");
		}


		Node nextNode;

		// Get the farthest node
		while ((nextNode = g.getNodeByCoords(node.getIPos() - vOffset, node.getJPos() - hOffset)) != null) {
			// System.out.println("Checking next: " + nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
			// System.out.println(node.getIPos() + " " + node.getJPos());
			// System.out.println(nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
			node = nextNode;
		}

		//First node
		Node first = node;

		Node right;
		Node left;

		Node other1;
		Node other2;


		switch(this.direction){
			case Tile.Direction.UP:
				right = g.getNodeByCoords(node.getIPos() + 1, node.getJPos() + 1);
				left = g.getNodeByCoords(node.getIPos() + 1, node.getJPos() - 1);
				System.out.println("up");
				break;
			case Tile.Direction.DOWN:
				right = g.getNodeByCoords(node.getIPos() - 1, node.getJPos() + 1);
				left = g.getNodeByCoords(node.getIPos() - 1, node.getJPos() - 1);
				System.out.println("down");
				break;
			case Tile.Direction.RIGHT:
				right = g.getNodeByCoords(node.getIPos() + 1, node.getJPos() - 1);
				left = g.getNodeByCoords(node.getIPos() - 1, node.getJPos() - 1);
				System.out.println("right");
				break;
			case Tile.Direction.LEFT:
				right = g.getNodeByCoords(node.getIPos() + 1, node.getJPos() + 1);
				left = g.getNodeByCoords(node.getIPos() - 1, node.getJPos() + 1);
				System.out.println("left");
				break;
			default:
				System.out.println("default");
				right = null;
				left = null;
		}

		Node rightfirst = right;
		Node leftfirst = left;

		while ((nextNode = g.getNodeByCoords(node.getIPos() + vOffset, node.getJPos() + hOffset)) != null) {
			//System.out.println("Binding: " + node.getIPos() + "," + node.getJPos() + " <-> " + nextNode.getIPos() + "," + nextNode.getJPos());
			// System.out.println("--------------------");
			// System.out.println(node.getIPos() + " " + node.getJPos());
			// System.out.println(nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
			

			if(((other1 = g.getNodeByCoords(right.getIPos() + vOffset, right.getJPos() + hOffset)) != null) && 
				((other2 = g.getNodeByCoords(left.getIPos() + vOffset, left.getJPos() + hOffset)) != null)){

					g.bindNodes(right
					,i + "_" + j + "-tr"
					,other1);
		
					g.bindNodes(other1
					,i + "_" + j + "-atr"
					,right);

					g.bindNodes(left
					,i + "_" + j + "-tr"
					,other2);

					g.bindNodes(other2
					,i + "_" + j + "-atr"
					,left);

					right = other1;
					left = other2;
			}

			g.bindNodes(nextNode
			,i + "_" + j + "-tr"
			,node);

			g.bindNodes(node
			,i + "_" + j + "-atr"
			,nextNode);
		
			node = nextNode;
		}

		Node last = node;

		Node rightlast = right;
		Node leftlast = left;

		//Case to bind the nodes and the last
		g.bindNodes(
			last,
			i + "_" + j + "-atr",
			first
		);

		g.bindNodes(
			first,
			i + "_" + j + "-tr",
			last
		);

		g.bindNodes(
			rightfirst,
			i + "_" + j + "-atr",
			rightlast
		);

		g.bindNodes(
			rightlast,
			i + "_" + j + "-tr",
			rightfirst
		);

		g.bindNodes(
			leftfirst,
			i + "_" + j + "-atr",
			leftlast
		);

		g.bindNodes(
			leftlast,
			i + "_" + j + "-tr",
			leftfirst
		);
	}

	@Override
	public void execute(Graph g) {

	}
}
