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

public class GameModel implements Observable, Verbose {
	private Level currentLevel;

	private final List<Observer> observers = new ArrayList<>();

	public GameModel() {
		this.currentLevel = null;
	}

	public void execute(int y, int x) {
		this.currentLevel.execute(y, x);
	}

	public void loadLevel(int levelNumber) {
		this.currentLevel = LevelManager.loadLevel(levelNumber);
		notifyObservers(this, this.currentLevel, "LOAD_LEVEL");

	}

	public void notifyWin() {
		SoundManager.stop();
		SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);
		notifyObservers(this, null, "GAME_WON");
	}

	public void setLevel(Level level) {
		this.currentLevel = level;
	}

	public Level getLevel() {
		return currentLevel;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
