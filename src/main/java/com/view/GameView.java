package com.view;

import java.awt.BorderLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.controller.GameController;
import com.core.Level;
import com.util.Observable;
import com.util.Observer;
import com.view.components.LevelViewComponent;
import com.view.components.MenuBarComponent;

public class GameView extends JPanel implements Observable {

	private LevelViewComponent levelView;
	private MenuBarComponent menuBar;

	// !private JButton undo;
	// !private JButton redo;

	private final List<Observer> observers = new ArrayList<>();

	public GameView() {
		this.menuBar = new MenuBarComponent();

		this.levelView = new LevelViewComponent();
		this.levelView.setLayout(new BorderLayout());
		JLabel placeholder = new JLabel("No level loaded", JLabel.CENTER);
		this.levelView.add(placeholder, BorderLayout.CENTER);

		this.setLayout(new BorderLayout());
		this.add(this.menuBar, BorderLayout.NORTH);
		this.add(this.levelView, BorderLayout.CENTER);

		// ! this.add(undoRedoPanel(gameEngine.getLevel()), BorderLayout.SOUTH);
	}

	// private JPanel undoRedoPanel(Level level) {
	// JPanel buttonPanel = new JPanel();
	// buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

	// ImageIcon iconUndo = new ImageIcon("assets/image/in-game-buttons/undo.png");
	// this.undo = new JButton(resizedIcon(iconUndo));
	// this.undo.putClientProperty("action", "UNDO");
	// this.undo.addActionListener(e -> notifyObservers(this, this.undo,
	// "UPDATE_MOVE"));

	// ImageIcon iconRedo = new ImageIcon("assets/image/in-game-buttons/redo.png");
	// this.redo = new JButton(resizedIcon(iconRedo));
	// this.redo.putClientProperty("action", "REDO");
	// this.redo.addActionListener(e -> notifyObservers(this, this.redo,
	// "UPDATE_MOVE"));

	// buttonPanel.add(this.undo);
	// buttonPanel.add(this.redo);

	// return buttonPanel;
	// }

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		return newIcon;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	public void rerender() {
		this.levelView.repaint();
	}

	public void setLevelView(Level level, GameController gameController) {
		if (this.levelView != null) {
			this.remove(this.levelView);
			if (gameController != null) {
				this.levelView.removeObserver(gameController);
			}
			this.levelView = null;
		}

		this.levelView = new LevelViewComponent(level);
		if (gameController != null) {
			this.levelView.addObserver(gameController);
		}
		this.add(this.levelView, BorderLayout.CENTER);
		this.revalidate();
		this.repaint();
	}

	public MenuBarComponent getMenuBar() {
		return this.menuBar;
	}

}
