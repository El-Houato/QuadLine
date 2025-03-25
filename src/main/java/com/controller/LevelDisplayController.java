package com.controller;

import com.util.Observable;
import com.util.Observer;

import javax.swing.JButton;

import com.GameEngine;

public class LevelDisplayController{
	private GameEngine gameEngine;

	// public LevelDisplayController(GameEngine gameEngine) {
	// 	this.gameEngine = gameEngine;
	// }

	// @Override
	// public void update(Observable o, Object arg, String action) {
	// 	if (action.equals("UPDATE_MOVE")) {
	// 		if (arg instanceof JButton) {
    //             JButton button = (JButton) arg;
    //             String buttonAction = (String) button.getClientProperty("action");
    //             if (buttonAction.equals("UNDO")) {
    //                 this.gameEngine.getLevel().getUndoRedoModel().undoAction();
    //             }

    //             if (buttonAction.equals("REDO")) {
    //                 this.gameEngine.getLevel().getUndoRedoModel().redoAction();
    //             }
	// 			this.gameEngine.getLevelDisplay().repaint();
    //         }
	// 	}
	// }
	
}
