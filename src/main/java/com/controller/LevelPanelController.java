package com.controller;

import com.util.Verbose;

import com.view.ui.LevelPanel;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LevelPanelController implements ActionListener, Verbose {
	private LevelPanel panel;

	public LevelPanelController(LevelPanel panel) {
		this.panel = panel;

		for (int i = 0; i < panel.getButtons().length; i++) {
			for (int j = 0; j < panel.getButtons()[i].length; j++) {
				panel.getButtons()[i][j].addActionListener(this);
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		JButton clickedButton = (JButton) e.getSource();
		Tile tile = (Tile) clickedButton.getClientProperty("tile");

		if (tile != null) {
			this.log("Button clicked: " + clickedButton.getActionCommand());
			this.log("Tile type: : " + tile.getType());

			if (tile instanceof RotationTile) {
				panel.rotateTile(clickedButton);
				this.log("The image of the rotation tile turned!");
			}
		}

		panel.getLevel().execTest();
		panel.refresh();
	}
}
