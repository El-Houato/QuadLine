package com.util;

public interface Observer<T> {
    void update(Observable o, Object arg, String action);
}