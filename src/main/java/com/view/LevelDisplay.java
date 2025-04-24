package com.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.GameEngine;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;
import com.view.ui.LevelView;

public class LevelDisplay extends JPanel implements Observable {
	private LevelView levelView;
	private InGameMenuBarView menuBar;
	private JButton undo;
	private JButton redo;
	
	private final List<Observer> observers = new ArrayList<>();

	public LevelDisplay(GameEngine gameEngine) {
		this.levelView = new LevelView(gameEngine.getLevel());
		this.menuBar = new InGameMenuBarView(gameEngine);

		this.setLayout(new BorderLayout());
		this.add(this.menuBar, BorderLayout.NORTH);
		this.add(this.levelView, BorderLayout.CENTER);
		this.add(undoRedoPanel(gameEngine.getLevel()), BorderLayout.SOUTH);
	}

	private JPanel undoRedoPanel(Level level) {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

		ImageIcon iconUndo = new ImageIcon("assets/image/in-game-buttons/undo.png");
		this.undo = new JButton(resizedIcon(iconUndo));
		ImageIcon iconRedo = new ImageIcon("assets/image/in-game-buttons/redo.png");
		this.redo = new JButton(resizedIcon(iconRedo));

		this.undo.putClientProperty("action", "UNDO");
		this.undo.addActionListener(e -> notifyObservers(this, this.undo, "UPDATE_MOVE"));

		this.redo.putClientProperty("action", "REDO");
		this.redo.addActionListener(e -> notifyObservers(this, this.redo, "UPDATE_MOVE"));

		buttonPanel.add(this.undo);
		buttonPanel.add(this.redo);

		return buttonPanel;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		return new ImageIcon(imageRedim);
	}

	public InGameMenuBarView getMenuBar() {
		return this.menuBar;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	public void updateUndoRedoButtons() {
		Level level = levelView.getLevel();
		if (level.getUndo().isEmpty()) {
			undo.setEnabled(false);
		} else {
			undo.setEnabled(true);
		}
		if (level.getRedo().isEmpty()) {
			redo.setEnabled(false);
		} else {
			redo.setEnabled(true);
		}
	}

}
