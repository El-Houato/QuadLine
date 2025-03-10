package com.core.tiles;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

public class LinkedRotationTile extends Tile {
    private Tile linkedTile;

	public LinkedRotationTile(int i, int j, int sides, Tile t) {
		super(i, j, sides);
		this.linkedTile = t;
	}

	@Override
	public String getType(){
		return "LINKED_ROTATION";
	}

    @Override
    public void bind(Graph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        // Lier les nœuds avec les actions DIRECT et INDIRECT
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

        // Assurer que linkedTile utilise aussi les mêmes labels
        if (linkedTile != null) {
            bindLinkedTile(g);
            System.out.println("[BIND] LinkedRotationTile at (" + getIPos() + ", " + getJPos() +
                            ") bound linked tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
        }
    }

    private void bindLinkedTile(Graph g){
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
    public void execute(Graph g) {
        // On exécute la rotation depuis la tuile liée (c'est elle qui doit tourner)
        GraphLabel actionLabel = new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_ROTATION);
        
        System.out.println("[EXECUTE] LinkedRotationTile at (" + getIPos() + ", " + getJPos() + ") executing " + actionLabel);
        
        g.execute(actionLabel);

        /*if (linkedTile != null) {
            System.out.println("Il y a une linked tile quon va ex");
            g.execute(actionLabel);
            System.out.println("[EXECUTE] Propagated rotation to linked tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
        }*/
    }

    // Affichage pour le debug
    @Override
    public void display() {
        super.display();
        System.out.println("------ Linked Rotation Tile ------");
        if (linkedTile != null) {
            System.out.println("Linked to tile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
        } else {
            System.out.println("No linked tile.");
        }
    }
}

