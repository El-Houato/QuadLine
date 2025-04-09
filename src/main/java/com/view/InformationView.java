package com.view;

import java.util.ArrayList;
import java.util.List;

import com.util.Observable;
import com.util.Observer;

public class InformationView implements Observable {

    private final List<Observer> observers = new ArrayList<>();

    public InformationView() {
        


    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
