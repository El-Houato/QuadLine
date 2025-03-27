package com.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.GameEngine;
import com.SceneManager;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;
import com.view.ui.LevelView;

public class LevelDisplay extends JPanel implements Observable {
	private LevelView levelView;
	private InGameMenuBarView menuBar;
	private final List<Observer> observers = new ArrayList<>();
	private GameEngine gameEngine;

	public LevelDisplay(Level level, GameEngine gameEngine) {
		this.levelView = new LevelView(level);
		this.gameEngine = gameEngine;
		this.menuBar = this.gameEngine.getMenuBarView();

		this.setLayout(new BorderLayout());
		this.add(this.menuBar, BorderLayout.NORTH);
		this.add(this.levelView, BorderLayout.CENTER);
		this.add(undoRedoPanel(level), BorderLayout.SOUTH);
	}

	public LevelView getLevelView(){
		return this.levelView;
	}

	private JPanel undoRedoPanel(Level level) {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

		ImageIcon iconUndo = new ImageIcon("assets/image/in-game-buttons/undo.png");
		JButton undo = new JButton(resizedIcon(iconUndo));
		ImageIcon iconRedo = new ImageIcon("assets/image/in-game-buttons/redo.png");
		JButton redo = new JButton(resizedIcon(iconRedo));

		undo.putClientProperty("action", "UNDO");
		undo.addActionListener(e -> notifyObservers(this, undo, "UPDATE_MOVE"));

		redo.putClientProperty("action", "REDO");
		redo.addActionListener(e -> notifyObservers(this, redo, "UPDATE_MOVE"));

		buttonPanel.add(undo);
		buttonPanel.add(redo);

		return buttonPanel;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

}
