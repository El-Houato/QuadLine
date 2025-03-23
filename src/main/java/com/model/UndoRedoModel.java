package com.model;

import java.util.ArrayList;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

public class UndoRedoModel {
	private Graph graph;
	private ArrayList<GraphLabel> undo;
	private ArrayList<GraphLabel> redo;

	public UndoRedoModel(Graph g) {
		this.graph = g;
	}

	public void undoAction() {
		GraphLabel lastAction = undo.get(undo.size()-1);
		this.graph.execute(lastAction.getReversedAction(), this);
		redo.add(lastAction);
		undo.remove(undo.size() - 1);
	}
	
	public void redoAction() {
		GraphLabel lastAction = redo.get(redo.size()-1);
		this.graph.execute(lastAction, this);
		undo.add(redo.get(redo.size()-1));
		redo.remove(redo.size() - 1);
	}

	public ArrayList<GraphLabel> getUndo() {
		return this.undo;
	}
	public ArrayList<GraphLabel> getRedo() {
		return this.redo;
	}
}
