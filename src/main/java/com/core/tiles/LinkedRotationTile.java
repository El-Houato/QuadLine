package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

public class LinkedRotationTile extends RotationTile {
	private List<LinkedTile> linkedTiles;

	public LinkedRotationTile(int i, int j, int sides) {
		super(i, j, sides);
		this.linkedTiles = new ArrayList<>();
	}

	@Override
	public String getType(){
		return "LINKED_ROTATION";
	}

	/** Permet de lier cette tuile à une autre */
	public void addLinkedRotationTile(LinkedTile tile) {
		if (tile != null && !linkedTiles.contains(tile)) {
			this.linkedTiles.add(tile);
			tile.addLinkedTile(this);
		}
	}

	// Exécute la rotation et la propage aux tuiles liées
    @Override
    public void execute(Graph g) {
        System.out.println("[EXECUTE] LinkedRotationTile at (" + getIPos() + ", " + getJPos() + ") is executing.");

        // Exécuter la rotation sur cette tuile
        applyRotation(g);

        // Propager la rotation aux tuiles liées
        for (LinkedTile linked : linkedTiles) {
            System.out.println(" -> Propagating rotation to linked tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
            linked.execute(g);
        }
    }

    // Applique la rotation (utilisation de GraphLabel pour l'action)
    private void applyRotation(Graph g) {
        GraphLabel label = new GraphLabel(getIPos() * 2, getJPos() * 2, GraphLabel.Action.DIRECT_ROTATION);
        g.execute(label);
        System.out.println("[ROTATE] Tile at (" + getIPos() + ", " + getJPos() + ") rotated.");
    }

    // Affichage pour le debug
    @Override
    public void display() {
        super.display();
        System.out.println("------ Linked Rotation Tiles ------");
        for (LinkedTile linked : linkedTiles) {
            System.out.println("Linked to rotation tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
        }
    }
}

