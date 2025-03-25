package com.model;

import java.util.Stack;

import com.core.graph.Graph;
import com.core.graph.GraphLabel;

public class UndoRedoModel {
	private Graph graph;
	private Stack<GraphLabel> undo = new Stack<>();
	private Stack<GraphLabel> redo = new Stack<>();

	public UndoRedoModel(Graph g) {
		this.graph = g;
	}

	public void undoAction() {
		GraphLabel lastAction = undo.pop();
		this.graph.execute(lastAction.getReversedAction(), this);
		redo.push(lastAction);
		System.out.println("Action undone!");
	}
	
	public void redoAction() {
		GraphLabel lastAction = redo.pop();
		this.graph.execute(lastAction, this);
		undo.push(lastAction);
		System.out.println("Action redone!");
	}

	public Stack<GraphLabel> getUndo() {
		return this.undo;
	}
	public void setUndo(Stack<GraphLabel> undo) {
        this.undo = undo;
    }
	public Stack<GraphLabel> getRedo() {
		return this.redo;
	}
	public void setRedo(Stack<GraphLabel> redo) {
        this.redo = redo;
    }
}
