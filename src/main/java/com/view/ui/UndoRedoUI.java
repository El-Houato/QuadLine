package com.view.ui;

import java.util.ArrayList;

import com.core.graph.GraphLabel;

public class UndoRedoUI {
	private ArrayList<GraphLabel> undo;
	private ArrayList<GraphLabel> redo;

	public void undoAction() {
		redo.add(undo.get(undo.size()-1));
		undo.remove(undo.size() - 1);
	}
	
}
