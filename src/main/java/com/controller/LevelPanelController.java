package com.controller;

import com.ui.LevelPanel;
import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LevelPanelController implements ActionListener{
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
        System.out.println("Bouton cliqué : " + clickedButton.getText());

		panel.getLevel().execTest();
		panel.refresh();
	}
}
