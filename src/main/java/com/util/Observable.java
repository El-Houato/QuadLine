package com.util;

import java.util.ArrayList;
import java.util.List;

import com.view.GameView;

public abstract class Observable {
    protected final List<Observer> observers = new ArrayList<Observer>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        this.observers.remove(observer);
    }

    protected void notifyObservers(Observable clazz, Object arg, String action) {
        for (Observer observer : observers) {
            observer.update(clazz, arg, action);
        }
    }
}