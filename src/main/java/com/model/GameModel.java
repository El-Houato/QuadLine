package com.model;

import com.util.Observer;
import com.util.Observable;

import com.util.Verbose;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
import java.util.ArrayList;
import java.util.List;

import com.LevelManager;
import com.core.Level;
import com.util.graph.GraphLabel;

/**
 * <h1>GameModel</h1>
 * <p>
 * The <b>GameModel</b> class represents the main model for the game logic.
 * It manages the current level, handles execution of player actions, level resets, hints, and win notifications.
 * The model also acts as an observer for level events and notifies its own observers (such as views or controllers) of changes.
 * </p>
 * <h2>Main Features:</h2>
 * <ul>
 *   <li>Stores and manages the current level (classic or editor level)</li>
 *   <li>Executes player actions on the level grid</li>
 *   <li>Handles level resets and reloads from the correct source</li>
 *   <li>Provides hint functionality using the level's solver</li>
 *   <li>Notifies observers of important game events (level loaded, reset, win, hint found, etc.)</li>
 *   <li>Implements <code>Observer</code> and <code>Observable</code> for MVC communication</li>
 * </ul>
 * 
 * @author Mohamed IBRIR
 */
public class GameModel implements Observer, Observable, Verbose {
	private Level currentLevel;

	private final List<Observer> observers = new ArrayList<>();

	/**
     * Constructs a new GameModel with no level loaded.
     */
	public GameModel() {
		this.currentLevel = null;
	}

	/**
     * Executes a player action at the specified grid coordinates.
     * Calls the execute method of the current level and clears any active hint.
     *
     * @param y The row index.
     * @param x The column index.
     */
	public void execute(int y, int x) {
		this.currentLevel.execute(y, x);
		this.currentLevel.setHintTile(null);
	}

	/**
     * Resets the current level to its initial state and notifies observers.
     */
	public void resetLevel() {
		this.currentLevel.resetLevel();
		notifyObservers(this, this.currentLevel, "LEVEL_RESET");
	}

	/**
     * Loads a classic level by its number, sets up observers, and notifies views.
     *
     * @param levelNumber The number of the level to load.
     */
	public void loadLevel(int levelNumber) {
		this.currentLevel = LevelManager.loadLevel(levelNumber);
		this.currentLevel.setHintTile(null);

		if (this.currentLevel != null) {
			this.currentLevel.addObserver(this);
		}
		notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
	}

	/**
     * Loads a custom/editor level by its file name, sets up observers, and notifies views.
     *
     * @param name The file name of the editor level to load.
     */
	public void loadLevelEditor(String name) {
		this.currentLevel = LevelManager.loadLevelEditor(name);
		if (this.currentLevel != null) {
			this.currentLevel.addObserver(this);
		}
		notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
	}

	/**
     * Notifies observers that the game has been won and plays the win sound effect.
     */
	public void notifyWin() {
		SoundManager.stop();
		SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);
		notifyObservers(this, null, "GAME_WON");
	}

	/**
     * Returns the current level.
     *
     * @return The current Level instance.
     */
	public Level getLevel() {
		return currentLevel;
	}

	/**
     * Returns the list of observers for this model.
     *
     * @return The list of observers.
     */
	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	/**
     * Requests a hint from the level's solver and notifies observers if a hint is found.
     */
	public void askHint() {
		GraphLabel[] hintTile = this.currentLevel.solve(15);

		System.out.println("SOLUTION SIZE " + hintTile.length);
		if (hintTile.length == 0 || hintTile == null) return;

		notifyObservers(this, null, "HINT_FOUND");

		this.currentLevel.setHintTile(hintTile[0].getRealCoords());
	}

	/**
     * Handles updates from observed objects (such as the Level).
     * Reacts to game events like win, level reset, or editor level reset.
     *
     * @param o      The observable object.
     * @param arg    Optional argument.
     * @param action The action/event string.
     */
	@Override
	public void update(Observable o, Object arg, String action) {
		if (action.equals("GAME_WON")) {
			this.notifyWin();
		}

		if (action.equals("LEVEL_RESET")) {
			this.currentLevel = LevelManager.reloadCurrentLevel();
			this.notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
		}

		if (action.equals("LEVEL_EDITOR_RESET")) {
			this.currentLevel = LevelManager.reloadCurrentLevelEditor();
			this.notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
    	}

		// if (action.equals("UPDATE_MOVE")) {
		// this.notifyObservers(this, null, "UPDATE_MOVE");
		// }
		// if (action.equals("UNDO_REDO")) {
		// this.notifyObservers(this, null, "UNDO_REDO");
		// }
	}

}
