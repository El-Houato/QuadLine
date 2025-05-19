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

/**
 * <h1>GameView</h1>
 * <p>
 * The <b>GameView</b> class is the main panel for displaying the game
 * interface.
 * It contains the menu bar and the level view, and manages their layout and
 * updates.
 * This class implements the {@link Observable} interface to allow controllers
 * and other
 * components to observe user actions and view changes.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Displays a customizable menu bar for in-game actions and navigation.</li>
 * <li>Displays the current level using a {@link LevelViewComponent}.</li>
 * <li>Supports dynamic replacement of the level view when the level
 * changes.</li>
 * <li>Implements the observer pattern for MVC architecture.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * Instantiate <code>GameView</code> and add it to your main application frame.
 * Use {@link #setLevelView(Level, GameController)} to update the displayed
 * level.
 * Register observers to react to user actions.
 * </p>
 *
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class GameView extends JPanel implements Observable {

	private LevelViewComponent levelView;
	private MenuBarComponent menuBar;

	// !private JButton undo;
	// !private JButton redo;

	private final List<Observer> observers = new ArrayList<>();

	/**
	 * Constructs a GameView with a menu bar and a placeholder level view.
	 */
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

	/**
	 * Returns a resized version of the given icon.
	 *
	 * @param icon The original ImageIcon.
	 * @return The resized ImageIcon.
	 */
	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		return newIcon;
	}

	/**
	 * Returns the list of observers registered to this view.
	 *
	 * @return The list of observers.
	 */
	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	/**
	 * Repaints the level view component.
	 */
	public void rerender() {
		this.levelView.repaint();
	}

	/**
	 * Sets the level view to display a new level, removing the old one if present.
	 * Registers the given game controller as an observer to the new level view.
	 *
	 * @param level          The {@link Level} to display.
	 * @param gameController The {@link GameController} to observe the new level
	 *                       view.
	 */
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

	/**
	 * Returns the menu bar component.
	 *
	 * @return The {@link MenuBarComponent}.
	 */
	public MenuBarComponent getMenuBar() {
		return this.menuBar;
	}

}