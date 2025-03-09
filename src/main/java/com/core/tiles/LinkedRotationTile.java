package com.core.tiles;

import java.util.HashSet;
import java.util.Set;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

public class LinkedRotationTile extends AbstractLinkedTile {
    private static final Set<LinkedRotationTile> executedTiles = new HashSet<>();

	public LinkedRotationTile(int i, int j, int sides) {
		super(i, j, sides);
	}

	@Override
	public String getType(){
		return "LINKED_ROTATION";
	}

	/** Permet de lier cette tuile à une autre */
	public void addLinkedRotationTile(LinkedTile tile) {
		if (tile != null) {
            addLinkedTile(tile);
		}
	}

	// Exécute la rotation et la propage aux tuiles liées
    @Override
    public void execute(Graph g) {
        if (executedTiles.contains(this)) {
            return; // Stopper la boucle infinie
        }
        executedTiles.add(this);

        System.out.println("[EXECUTE] LinkedRotationTile at (" + getIPos() + ", " + getJPos() + ") is executing.");

        // Exécuter la rotation sur cette tuile
        applyRotation(g);

        // Propager la rotation aux tuiles liées
        for (AbstractLinkedTile linked : getLinkedTiles()) {
            System.out.println(" -> Propagating rotation to linked tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
            linked.execute(g);
        }
        executedTiles.clear();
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
        for (AbstractLinkedTile linked : getLinkedTiles()) {
            System.out.println("Linked to rotation tile at (" + linked.getIPos() + ", " + linked.getJPos() + ")");
        }
    }
}

