package com.controller;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

import com.model.LevelEditorModel;
import com.view.LevelEditorView;

import com.core.tiles.*;

public class LevelEditorController implements Observer {
	private LevelEditorModel model;
	private LevelEditorView view;

	public LevelEditorController(LevelEditorModel model, LevelEditorView view) {
		this.model = model;
		this.view = view;
		this.view.addObserver(this);
	}

	@Override
	public void update(Observable o, Object arg, String action) {
		if (o instanceof LevelEditorView) {
			if (action.equals("item-selected")) {
				if (arg instanceof Class<?>) {
					Class<?> clazz = (Class<?>) arg;
					if (Tile.class.isAssignableFrom(clazz)) {
						this.model.setCurrentTile((Class<? extends Tile>) clazz);
					}
				}
			}

			if (action.equals("tile-placed")) {
				if (arg instanceof int[]) {
					final int[] pos = (int[]) arg;

					this.model.setTile(pos[0], pos[1]);
				}
			}
		}
	}
}