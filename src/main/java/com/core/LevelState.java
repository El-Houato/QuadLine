package com.core;

import com.core.graph.QuadLineNode;
import com.core.tiles.Tile;

import java.util.ArrayList;
import java.util.List;

public class LevelState {
    private final List<QuadLineNode> savedNodes;
    private final Tile[][] savedTiles;

    public LevelState(List<QuadLineNode> currentNodes, Tile[][] currentTiles) {
        this.savedNodes = deepCopyNodes(currentNodes);
        this.savedTiles = deepCopyTiles(currentTiles);
    }

    private List<QuadLineNode> deepCopyNodes(List<QuadLineNode> nodes) {
        List<QuadLineNode> copies = new ArrayList<>();
        for (QuadLineNode node : nodes) {
            copies.add(node.deepCopy());
        }
        return copies;
    }

    public void applyTo(List<QuadLineNode> targetNodes, Tile[][] targetTiles) {
        for (int i = 0; i < targetNodes.size(); i++) {
            targetNodes.get(i).copyFrom(savedNodes.get(i));
        }
        for (int i = 0; i < targetTiles.length; i++) {
            for (int j = 0; j < targetTiles[i].length; j++) {
                if (targetTiles[i][j] != null && savedTiles[i][j] != null) {
                    targetTiles[i][j].copyFrom(savedTiles[i][j]);
                }
            }
        }
    }

    private Tile[][] deepCopyTiles(Tile[][] tiles) {
        Tile[][] copy = new Tile[tiles.length][tiles[0].length];
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                if (tiles[i][j] != null) {
                    copy[i][j] = tiles[i][j].clone();
                }
            }
        }
        return copy;
    }
}
