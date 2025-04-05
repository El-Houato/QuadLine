package com.view;

import com.GameEngine.GameState;
import com.model.LevelEditorModel;

// Own package utils
import com.util.Observer;
import com.util.Observable;
import com.util.HitboxDebug;

import java.util.ArrayList;
import java.util.List;

// GUI Utils
import javax.swing.*;

public class LevelEditorView extends JPanel implements Observer, Observable, HitboxDebug {

	private final List<Observer> observers = new ArrayList<>();

	public LevelEditorView(LevelEditorModel model) {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		JLabel titleLabel = new JLabel("Level Editor");
		add(titleLabel);

		JButton homeButton = new JButton("HOME");
		homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));
		add(homeButton);

		JButton saveButton = new JButton("Save Level");
		saveButton.addActionListener(e -> notifyObservers(this, null, "SAVE_LEVEL"));
		add(saveButton);

		JButton loadButton = new JButton("Load Level");
		loadButton.addActionListener(e -> notifyObservers(this, null, "LOAD_LEVEL"));
		add(loadButton);
	}

	@Override
	public void update(Observable o, Object arg, String action) {

	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}