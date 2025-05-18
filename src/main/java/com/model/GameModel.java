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

public class GameModel implements Observer, Observable, Verbose {
	private Level currentLevel;

	private final List<Observer> observers = new ArrayList<>();

	public GameModel() {
		this.currentLevel = null;
	}

	public void execute(int y, int x) {
		this.currentLevel.execute(y, x);
		this.currentLevel.setHintTile(null);
	}

	public void resetLevel() {
		this.currentLevel.resetLevel();
		notifyObservers(this, this.currentLevel, "LEVEL_RESET");
	}

	public void loadLevel(int levelNumber) {
		this.currentLevel = LevelManager.loadLevel(levelNumber);
		this.currentLevel.setHintTile(null);

		if (this.currentLevel != null) {
			this.currentLevel.addObserver(this);
		}
		notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
	}

	public void loadLevelEditor(String name) {
		this.currentLevel = LevelManager.loadLevelEditor(name);
		if (this.currentLevel != null) {
			this.currentLevel.addObserver(this);
		}
		notifyObservers(this, this.currentLevel, "LOAD_LEVEL");
	}

	public void notifyWin() {
		SoundManager.stop();
		SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);
		notifyObservers(this, null, "GAME_WON");
	}

	public Level getLevel() {
		return currentLevel;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	public void askHint() {
		GraphLabel[] hintTile = this.currentLevel.solve(15);

		System.out.println("SOLUTION SIZE " + hintTile.length);
		if (hintTile.length == 0 || hintTile == null) return;

		notifyObservers(this, null, "HINT_FOUND");

		this.currentLevel.setHintTile(hintTile[0].getRealCoords());
	}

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
