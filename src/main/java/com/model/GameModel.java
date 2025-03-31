package com.model;

import com.util.Observer;
import com.util.Observable;

import com.util.Verbose;

import java.util.ArrayList;
import java.util.List;

import com.core.Level;

public class GameModel implements Observer, Observable, Verbose {
	private String state;
	private Level currentLevel = null;

	private final List<Observer> observers = new ArrayList<>();

	public GameModel() {

	}

	public void setState(String newState) {
		this.state = newState;
		this.notifyObservers(this, newState, "state_changed");
	}

	public void update(float deltaTime) {
		this.notifyObservers(this, null, "update");
	}

	public String getState() {
		return this.state;
	}

	public void startTestLevel() {
		// this.currentLevel = new Level(5);
		// this.currentLevel.createLevel(2);

		// // Test and analyse functions
		// this.currentLevel.display();
		// this.currentLevel.execTest();

		// this.currentLevel.display();
		// this.currentLevel.execTest();

		// this.currentLevel.display();
		// this.currentLevel.execTest();

		// this.currentLevel.display();
		// this.currentLevel.execTest();

		// this.currentLevel.display();
	}

	// Observer interface
	public void update(Observable o, Object arg, String action) {
		if (o instanceof Level) {
			Level model = (Level) o;

			this.log("Update from {Level}");
		}
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
