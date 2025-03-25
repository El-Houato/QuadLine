package com.model;

import java.util.ArrayList;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;

public class UndoRedoModel {
	private QuadLineGraph graph;
	private ArrayList<GraphLabel> undo = new ArrayList<>();
	private ArrayList<GraphLabel> redo = new ArrayList<>();

	public UndoRedoModel(QuadLineGraph g) {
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
	public void setUndo(ArrayList<GraphLabel> undo) {
        this.undo = undo;
    }
	public ArrayList<GraphLabel> getRedo() {
		return this.redo;
	}
	public void setRedo(ArrayList<GraphLabel> redo) {
        this.redo = redo;
    }
}
