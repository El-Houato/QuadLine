package com.core;

import com.core.tiles.RotationTile;
import com.core.tiles.Tile;
import com.model.UndoRedoModel;
import com.view.ui.ImageLoader;

import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.core.tiles.FragileTile;

public class TileTest {
    public static void main(String[] args) {
        Tile baseTile = new RotationTile(0, 0, 4);
        
        Tile fragileTile = new FragileTile(baseTile, 2);
        
        System.out.println("État initial de la tuile fragile:");
        System.out.println("Type: " + fragileTile.getType());
        System.out.println("Utilisations restantes: " + ((FragileTile) fragileTile).getUsesLeft());

        System.out.println("\nExécution de la tuile fragile 4 fois:");

        for (int i = 0; i < 4; i++) {
            System.out.println("\n--- Exécution " + (i + 1) + " ---");
			QuadLineGraph g = new QuadLineGraph();
            fragileTile.execute(g, new UndoRedoModel(g));
            System.out.println("Utilisations restantes: " + ((FragileTile) fragileTile).getUsesLeft());
        }

        System.out.println("\nÉtat de la tuile fragile après 4 exécutions:");
        System.out.println("Utilisations restantes: " + ((FragileTile) fragileTile).getUsesLeft());
        System.out.println("Icone (devrait être INERT après avoir dépassé les utilisations): " + fragileTile.getIcon());
		ImageIcon inertIcon = ImageLoader.getImage("INERT");
		System.out.println("Icône INERT : " + inertIcon.toString());
    }
}
