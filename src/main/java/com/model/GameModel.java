package com.model;

import com.util.Observer;
import com.util.Observable;

import com.util.Verbose;

import java.util.ArrayList;
import java.util.List;

import com.core.Level;

public class GameModel implements Observer, Observable, Verbose {
	private Level currentLevel;

	private final List<Observer> observers = new ArrayList<>();

	public GameModel() {
		this.currentLevel = null;
	}

	public void setState(String newState) {
		this.notifyObservers(this, newState, "state_changed");
	}

	public void update(float deltaTime) {
		this.notifyObservers(this, null, "update");
	}

	// Observer interface
	public void update(Observable o, Object arg, String action) {
		if (o instanceof Level) {
			Level model = (Level) o;

			// this.log("Update from {Level}");
		}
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
