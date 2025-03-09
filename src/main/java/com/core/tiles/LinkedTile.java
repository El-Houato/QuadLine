package com.core.tiles;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

import java.util.ArrayList;
import java.util.List;

public class LinkedTile extends Tile {
	private List<LinkedTile> linkedTiles ;

	public LinkedTile(int i, int j, int sides) {
		super(i, j, sides);
		this.linkedTiles = new ArrayList<>();
	}

	@Override
	public String getType() {
		return "LINKED";
	}

	public List<LinkedTile> getLinkedTiles(){
		return this.linkedTiles;
	}

	/** Lie cette tuile à une autre pour partager les actions */
	public void addLinkedTile(Tile tile) {
		if (tile != null && (tile instanceof LinkedTile || tile instanceof LinkedRotationTile) && !linkedTiles.contains(tile)) {
			linkedTiles.add((LinkedTile) tile);
			if (tile instanceof LinkedTile) {
				((LinkedTile) tile).addLinkedTile(this);
			} else if (tile instanceof LinkedRotationTile) {
				((LinkedRotationTile) tile).addLinkedRotationTile(this);
			}
		}
	}	

	/** Exécute l'action et propage aux tuiles liées */
	@Override
	public void execute(Graph g) {
		System.out.println("[INFO] Executing LinkedTile at (" + getIPos() + ", " + getJPos() + ")");

		// Exécuter l'action pour cette tuile
		super.execute(g);

		// Propager l'action à toutes les tuiles liées
		for (LinkedTile linkedTile : linkedTiles) {
			System.out.println("[INFO] Propagating action to LinkedTile at (" + linkedTile.getIPos() + ", " + linkedTile.getJPos() + ")");
			linkedTile.execute(g);
		}
	}

	@Override
    public void display() {
        super.display();
        System.out.println("------ Linked Tiles ------");
        for (LinkedTile linked : linkedTiles) {
            System.out.println("Linked to tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
        }
    }

	public void applyRotation(Graph g) {
		GraphLabel label = new GraphLabel(getIPos() * 2, getJPos() * 2, GraphLabel.Action.DIRECT_ROTATION);
		g.execute(label);
		System.out.println("[ROTATE] LinkedTile at (" + getIPos() + ", " + getJPos() + ") rotated.");
	}
	

}
