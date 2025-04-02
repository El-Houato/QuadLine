// package com.model;

// import java.util.Stack;

// import com.core.graph.QuadLineGraph;
// import com.util.graph.GraphLabel;

// public class UndoRedoModel {

// 	private QuadLineGraph graph;
// 	private Stack<GraphLabel> undo = new Stack<>();
// 	private Stack<GraphLabel> redo = new Stack<>();

// 	public UndoRedoModel(QuadLineGraph g) {
// 		this.graph = g;
// 	}

// 	public void undoAction() {
// 		if (!undo.isEmpty()) {
// 			GraphLabel lastAction = this.undo.pop();
// 			this.graph.execute(lastAction.getReversedAction(), this);
// 			this.redo.push(lastAction);
// 		}
// 	}
	
// 	public void redoAction() {
// 		if (!redo.isEmpty()) {
// 			GraphLabel lastAction = this.redo.pop();
// 			lastAction.setIsRedoneAction(true);
// 			this.graph.execute(lastAction, this);
// 			this.undo.push(lastAction);
			
// 		}
// 	}

// 	public void registerAction(GraphLabel label) {
//         undo.push(label);
//         redo.clear();
//     }

// 	public Stack<GraphLabel> getUndo() {
// 		return this.undo;
// 	}
// 	public void setUndo(Stack<GraphLabel> undo) {
//         this.undo = undo;
//     }
// 	public Stack<GraphLabel> getRedo() {
// 		return this.redo;
// 	}
// 	public void setRedo(Stack<GraphLabel> redo) {
//         this.redo = redo;
//     }
// }
