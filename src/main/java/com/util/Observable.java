package com.util;

import java.util.List;

public interface Observable {

	// Chaque instance d'une classe Observable aura sa propre liste d'observers
	List<Observer> getObservers();

	default void addObserver(Observer observer) {
		if (!getObservers().contains(observer)) { // Évite les doublons
			getObservers().add(observer);
		}
	}

	default void removeObserver(Observer observer) {
		getObservers().remove(observer);
	}

	default void notifyObservers(Observable clazz, Object arg, String action) {
		for (Observer observer : getObservers()) {
			observer.update(clazz, arg, action);
		}
	}
}
