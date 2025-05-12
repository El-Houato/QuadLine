package com.core.tiles;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;

public class LinkedRotationTile extends Tile {
    private Tile linkedTile;

    public LinkedRotationTile(int i, int j, int sides, Tile t) {
		super(i, j, sides);
		this.linkedTile = t;
        this.type = "LINKED_ROTATION";
	}
    
    public void setLinkedTile(Tile linkedTile) {
        this.linkedTile = linkedTile;
    }

    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < this.nodes.size(); k++) {
            g.bindNodes(
                this.nodes.get(k % this.sides),
                new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
                this.nodes.get((k + 1) % this.sides)
            );

            g.bindNodes(
                this.nodes.get((k + 1) % this.sides),
                new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
                this.nodes.get(k % this.sides)
            );
        }

        if (linkedTile != null) {
            bindLinkedTile(g);
        }
    }

    private void bindLinkedTile(QuadLineGraph g){
        final int i = linkedTile.pos[0] * 2;
        final int j = linkedTile.pos[1] * 2;
        for (int k = 0; k < linkedTile.nodes.size(); k++) {
            g.bindNodes(
                linkedTile.nodes.get(k % linkedTile.sides),
                new GraphLabel(i, j, GraphLabel.Action.INDIRECT_ROTATION),
                linkedTile.nodes.get((k + 1) % linkedTile.sides)
            );

            g.bindNodes(
                linkedTile.nodes.get((k + 1) % linkedTile.sides),
                new GraphLabel(i, j, GraphLabel.Action.DIRECT_ROTATION),
                linkedTile.nodes.get(k % linkedTile.sides)
            );
        }
    }


    @Override
    public void execute(QuadLineGraph g) {
        System.out.println("[LinkedRotationTile] Executing on tile at (" + this.pos[0] + ", " + this.pos[1] + ")");
        GraphLabel actionLabel = new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION);
        g.execute(actionLabel, true);

        if (linkedTile != null) {
            System.out.println("[LinkedRotationTile] Executing on linked tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
            g.execute(new GraphLabel(linkedTile.pos[0]*2, linkedTile.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION), false);
            
        }
    }

    // @Override
    // public void display() {
    //     // super.display();
    //     System.out.println("------ Linked Rotation Tile ------");
    //     if (linkedTile != null) {
    //         System.out.println("Linked to tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
    //     } else {
    //         System.out.println("No linked tile.");
    //     }
    // }
}

