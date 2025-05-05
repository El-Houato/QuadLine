package com.controller;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

import com.model.LevelEditorModel;
import com.view.LevelEditorView;

import com.core.tiles.*;

import javax.swing.JOptionPane;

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

			if (action.equals("level-saved")) {
				String fileName = JOptionPane.showInputDialog(null, "Level name:");

				if (fileName == null) return; // If no names, abort

				this.model.saveLevel(fileName);
			}

			if (arg instanceof int[]) {
				final int[] pos = (int[]) arg;

				if (action.equals("tile-placed")) {
					this.model.setTile(pos[0], pos[1]);
				}

				// Rotate
				if (action.equals("rotate-tile-left")) {
					this.model.rotateTileLeft(pos[0], pos[1]);
				}

				if (action.equals("rotate-tile-right")) {
					this.model.rotateTileRight(pos[0], pos[1]);
				}

				// Add ans delete segment
				if (action.equals("toogle-segment-up")) {
					this.model.toogleSegmentUp(pos[0], pos[1]);
				}

				if (action.equals("toogle-segment-right")) {
					this.model.toogleSegmentRight(pos[0], pos[1]);
				}

				if (action.equals("toogle-segment-bottom")) {
					this.model.toogleSegmentBottom(pos[0], pos[1]);
				}

				if (action.equals("toogle-segment-left")) {
					this.model.toogleSegmentLeft(pos[0], pos[1]);
				}

				if (action.equals("tile-deleted")) {
					this.model.deleteTile(pos[0], pos[1]);
				}
			}
		}
	}
}