package com.util;

public interface Observer {
    void update(Observable o, Object arg, String action);
}