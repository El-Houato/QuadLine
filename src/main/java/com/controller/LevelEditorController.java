package com.controller;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

import com.model.LevelEditorModel;
import com.view.LevelEditorView;
import com.GameEngine;
import com.core.tiles.Tile;

import javax.swing.JOptionPane;

/**
 * <h1>LevelEditorController</h1>
 * <p>
 * The <b>LevelEditorController</b> class acts as the controller for the level
 * editor module.
 * It manages the interactions between the LevelEditorView (GUI) and the
 * LevelEditorModel (data and logic).
 * This controller listens to user actions from the view, updates the model
 * accordingly,
 * and ensures that changes are reflected in the view and other parts of the
 * application.
 * </p>
 * <h2>Main Responsibilities:</h2>
 * <ul>
 * <li>Handles tile selection, placement, rotation, and deletion events from the
 * view</li>
 * <li>Manages segment and garage toggling on tiles</li>
 * <li>Handles saving of custom levels and updates the survival mode view when a
 * new level is saved</li>
 * <li>Implements the <code>Observer</code> interface to react to view
 * events</li>
 * </ul>
 *
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @version 1.0
 */
public class LevelEditorController implements Observer {

	private LevelEditorModel model;
	private LevelEditorView view;
	private GameEngine gameEngine;

	/**
	 * Constructs a LevelEditorController that links the given model, view, and game
	 * engine.
	 * Registers itself as an observer of the view to handle user actions.
	 *
	 * @param model      The LevelEditorModel containing the level data and logic.
	 * @param view       The LevelEditorView providing the GUI for the editor.
	 * @param gameEngine The main GameEngine instance (used to update other views,
	 *                   etc.).
	 */
	public LevelEditorController(LevelEditorModel model, LevelEditorView view, GameEngine gameEngine) {
		this.gameEngine = gameEngine;
		this.model = model;
		this.view = view;
		this.view.addObserver(this);
	}

	/**
	 * Handles notifications from the LevelEditorView.
	 * Processes user actions such as tile selection, placement, rotation,
	 * segment/garage toggling, and saving.
	 * Updates the model accordingly and refreshes the survival mode view when a new
	 * level is saved.
	 *
	 * @param o      The observable object (should be the LevelEditorView).
	 * @param arg    Optional argument (e.g., tile class or grid position).
	 * @param action The action string describing the user event.
	 */
	@SuppressWarnings("unchecked")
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

				if (fileName == null)
					return; // If no names, abort

				this.model.saveLevel(fileName);
				this.gameEngine.getSurvivalModeView().refreshLevelList(); // ! Nouvelle ligne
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
				if (action.equals("toggle-segment-up")) {
					this.model.toggleSegmentUp(pos[0], pos[1]);
				}

				if (action.equals("toggle-segment-right")) {
					this.model.toggleSegmentRight(pos[0], pos[1]);
				}

				if (action.equals("toggle-segment-bottom")) {
					this.model.toggleSegmentBottom(pos[0], pos[1]);
				}

				if (action.equals("toggle-segment-left")) {
					this.model.toggleSegmentLeft(pos[0], pos[1]);
				}

				if (action.equals("toggle-garage-up")) {
					this.model.toggleGarageUp(pos[0], pos[1]);
				}

				if (action.equals("toggle-garage-right")) {
					this.model.toggleGarageRight(pos[0], pos[1]);
				}

				if (action.equals("toggle-garage-bottom")) {
					this.model.toggleGarageBottom(pos[0], pos[1]);
				}

				if (action.equals("toggle-garage-left")) {
					this.model.toggleGarageLeft(pos[0], pos[1]);
				}

				if (action.equals("tile-deleted")) {
					this.model.deleteTile(pos[0], pos[1]);
				}
			}
		}
	}
}