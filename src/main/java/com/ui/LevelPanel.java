package com.ui;

import javax.swing.*;
import java.awt.*;
import com.core.Level;
import com.core.tiles.Tile;
import com.core.graph.Node;

public class LevelPanel extends JPanel {
    private TileButton[][] buttons;
    private Level level;

    public LevelPanel(Level level) {
        this.level = level;
        int size = level.getSize();
        this.setLayout(new GridLayout(size * 2, size * 2));

        buttons = new TileButton[size * 2][size * 2];

        // Générer les boutons en fonction des tuiles
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Tile tile = level.getTile(i, j);
                if (tile != null) {
                    addTileButtons(tile);
                } else {
                    addEmptyButtons(i, j);
                }
            }
        }
    }

    private void addTileButtons(Tile tile) {
        int i = tile.getIPos() * 2;
        int j = tile.getJPos() * 2;

        buttons[i - 1][j] = createButton(i - 1, j, "UP");
        buttons[i + 1][j] = createButton(i + 1, j,"DOWN");
        buttons[i][j - 1] = createButton(i, j - 1, "LEFT");
        buttons[i][j + 1] = createButton(i, j + 1, "RIGHT");

        this.add(buttons[i - 1][j]);
        this.add(buttons[i + 1][j]);
        this.add(buttons[i][j - 1]);
        this.add(buttons[i][j + 1]);
    }

    private void addEmptyButtons(int i, int j) {
        buttons[i * 2][j * 2] = new TileButton(i * 2, j * 2, "empty");
        this.add(buttons[i * 2][j * 2]);
    }

    private TileButton createButton(int i, int j, String segmentType) {
        TileButton button = new TileButton(i, j, segmentType);
        button.addMouseListener(new TileButtonListener(level, button));
        return button;
    }
}
