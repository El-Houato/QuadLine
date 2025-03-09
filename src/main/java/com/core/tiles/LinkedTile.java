package com.core.tiles;

import java.util.HashSet;
import java.util.Set;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;


public class LinkedTile extends AbstractLinkedTile {
private static final Set<LinkedTile> executedTiles = new HashSet<>();

	public LinkedTile(int i, int j, int sides) {
		super(i, j, sides);
	}

	@Override
	public String getType() {
		return "LINKED";
	}	

	/** Exécute l'action et propage aux tuiles liées */
	@Override
	public void execute(Graph g) {
		if (executedTiles.contains(this)) {
            return; // Évite l'exécution répétée
        }
        executedTiles.add(this);
		System.out.println("[INFO] Executing LinkedTile at (" + getIPos() + ", " + getJPos() + ")");

		// Exécuter l'action pour cette tuile
		super.execute(g);

		// Propager l'action à toutes les tuiles liées
		for (AbstractLinkedTile linkedTile : getLinkedTiles()) {
			System.out.println("[INFO] Propagating action to LinkedTile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
			linkedTile.execute(g);
		}
		executedTiles.clear();
	}

	@Override
    public void display() {
        super.display();
        System.out.println("------ Linked Tiles ------");
        for (AbstractLinkedTile linked : getLinkedTiles()) {
            System.out.println("Linked to tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
        }
    }

	public void applyRotation(Graph g) {
		GraphLabel label = new GraphLabel(getIPos() * 2, getJPos() * 2, GraphLabel.Action.DIRECT_ROTATION);
		g.execute(label);
		System.out.println("[ROTATE] LinkedTile at (" + getIPos() + ", " + getJPos() + ") rotated.");
	}
	

}
