package com.core.tiles;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.core.graph.QuadLineNode;
import com.util.graph.GraphLabel;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import com.view.ui.ImageLoader;

public class HexTile extends Tile {

    public HexTile(int i, int j) {
        super(i, j, 6);
    }

    @Override
    public String getType() {
        return "HEX";
    }

    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    /**
     * Retourne les positions des 6 nœuds autour d’un hexagone régulier
     * à sommet plat (flat-top).
     * Ordre des noeuds (pour rotation dans le bon sens) :
     * 0 - Top-Left
     * 1 - Top-Right
     * 2 - Right
     * 3 - Bottom-Right
     * 4 - Bottom-Left
     * 5 - Left
     */
    @Override
    public List<int[]> getNodeOffsets() {
        List<int[]> offsets = new ArrayList<>();
        offsets.add(new int[] { -1, -1 }); // 0: Top-Left
        offsets.add(new int[] { 1, -1 }); // 1: Top-Right
        offsets.add(new int[] { 2, 0 }); // 2: Right
        offsets.add(new int[] { 1, 1 }); // 3: Bottom-Right
        offsets.add(new int[] { -1, 1 }); // 4: Bottom-Left
        offsets.add(new int[] { -2, 0 }); // 5: Left
        return offsets;
    }

    /**
     * Ajoute les liens de rotation entre les nœuds dans le graphe.
     * Chaque node est connecté à son suivant (CW) et à son précédent (ACW).
     */
    @Override
    public void bind(QuadLineGraph g) {
        final int i = this.pos[0] * 2;
        final int j = this.pos[1] * 2;

        for (int k = 0; k < 6; k++) {
            QuadLineNode from = this.nodes.get(k);
            QuadLineNode toCW = this.nodes.get((k + 1) % 6);
            QuadLineNode toACW = this.nodes.get((k + 5) % 6);

            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.INDIRECT_CLOCKWISE_ROTATION), toCW); // CW
            g.bindNodes(from, new GraphLabel(i, j, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), toACW); // ACW
        }
    }

    /**
     * Effectue une rotation directe dans le graphe pour ce tile.
     */
    @Override
    public void execute(QuadLineGraph g) {
        g.execute(new GraphLabel(this.pos[0] * 2, this.pos[1] * 2, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION), true);
        SoundManager.playSoundEffect(SoundEffect.ROTATION_SOUND_EFFECT);
    }
}
