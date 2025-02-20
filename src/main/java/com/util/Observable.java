package com.util;

import java.util.ArrayList;
import java.util.List;

public interface Observable {
	final List<Observer> observers = new ArrayList<Observer>();

	default void addObserver(Observer observer) {
		observers.add(observer);
	}

	default void removeObserver(Observer observer) {
		this.observers.remove(observer);
	}

	default void notifyObservers(Observable clazz, Object arg, String action) {
		for (Observer observer : observers) {
			observer.update(clazz, arg, action);
		}
	}
}