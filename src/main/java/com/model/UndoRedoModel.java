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
		if (!undo.isEmpty()) {
			GraphLabel lastAction = this.undo.pop();
			this.graph.execute(lastAction.getReversedAction(), this);
			this.redo.push(lastAction);
			System.out.println("Action undone!");
			System.out.println("Contenu de la pile undo:");
			for (GraphLabel element : this.undo) {
				System.out.println(element);
			}
			System.out.println("Contenu de la pile redo:");
			for (GraphLabel element : this.redo) {
				System.out.println(element);
			}
		}
	}
	
	public void redoAction() {
		if (!redo.isEmpty()) {
			GraphLabel lastAction = this.redo.pop();
			lastAction.setIsRedoneAction(true);
			this.graph.execute(lastAction, this);
			this.undo.push(lastAction);
			System.out.println("Action redone!");
			System.out.println("Contenu de la pile redo:");
			for (GraphLabel element : this.redo) {
				System.out.println(element);
			}
			System.out.println("Contenu de la pile undo:");
			for (GraphLabel element : this.undo) {
				System.out.println(element);
			}
		}
	}

	public void registerAction(GraphLabel label) {
        undo.push(label);
        redo.clear();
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
