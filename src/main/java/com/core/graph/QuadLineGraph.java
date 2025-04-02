package com.core.graph;

import com.util.graph.*;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;

import java.util.HashSet;
import java.util.Set;

import java.util.ArrayList;

import com.core.Level;
import com.core.segments.*;

/**
 * QuadLineGraph class extends a Graph with QuadLineNodes
 * So it's a graph with more functions like execute and using only Nodes and
 * Segements
 * 
 * @author Maxence ABRILE
 * @author Sarah El MAHBOUB
 * @since 2025-03-22
 */
public class QuadLineGraph extends Graph<QuadLineNode> {
	private Level level;

	public QuadLineGraph(Level level) {
		super();
		this.nodes = new ArrayList<QuadLineNode>();
		this.level = level;
	}

	// QuadLineGraph logic

	/**
	 * The main method of the game.
	 * It moves all segments according to some conditions and
	 * a label (which is the key to go from a node to another).
	 * 
	 * @param label GraphLabel
	 * 
	 * @return void
	 * 
	 * @author Maxence ABRILE
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22
	 */
	public void execute(GraphLabel label) {
		if (isLevelSolved()) {
			System.out.println("Level Solved");
			SoundManager.stop();
			SoundManager.playSoundEffect(SoundEffect.WIN_SOUND_EFFECT);
			return;
		}
		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();

			if (segment != null) {
				System.out.println("[DEBUG] Segment trouvé à la position : " + currentNode.getCoords()[0] + ", " + currentNode.getCoords()[1]);
			}

			if (segment == null)
				continue;

			// System.out.println("[DEBUG] un segment a ete trouve (" +
			// currentNode.getIPos() + ", " + currentNode.getJPos() + ")");

			// Teleportation logic
			if (currentNode instanceof QuadLineTeleportationNode) {
				QuadLineTeleportationNode teleportNode = (QuadLineTeleportationNode) currentNode;
				teleportNode.checkForTeleportation();
			}
			GraphLabel reverse = label.getReversedAction();
			QuadLineNode previousNode = (QuadLineNode) currentNode.getPaths().get(reverse); 
			//Undo Redo logic:
			if (!label.getIsReversedAction()) {
				if (!label.getIsRedoneAction()) {
					this.level.registerAction(label);
				}
			}

			if (!segment.isHeavy()) {
				currentNode.moveSeg(label);
				continue;
			}

			if (previousNode != null &&
					previousNode.getNextContent() == currentNode.getCurrentContent())
				currentNode.moveSeg(label);
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			System.out.println("appel sur node " + k);
			this.nodes.get(k).update();
		}
	}

	/**
	 * Checks the validity of the graph,
	 * or in other words, checks if every segment is
	 * well positioned.
	 * 
	 * @return boolean
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public boolean isValid() {
		for (QuadLineNode node : this.nodes) {
			if (!node.isValid())
				return false;
		}

		return true;
	}

	/**
	 * Checks if a list of labels is a valid solution.
	 * 
	 * @param paths ArrayList<GraphLabel>
	 * 
	 * @return boolean
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public boolean isValidSolution(final ArrayList<GraphLabel> paths) {
		for (int i = 0; i < paths.size(); i++) {
			this.execute(paths.get(i));
			this.display();
		}

		final boolean isValidSolution = this.isValid();

		for (int i = paths.size() - 1; i >= 0; i--) {
			this.execute(paths.get(i).getReversedAction());
		}

		return isValidSolution;
	}

	/**
	 * [FOR BACKTRACKING]
	 * Returns all move having an influence on segments.
	 * 
	 * @return GraphLabel[]
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public GraphLabel[] getPossibleMoves() {
		Set<GraphLabel> paths = new HashSet<GraphLabel>();

		for (QuadLineNode node : this.nodes) {
			if (node.isEmpty())
				continue;

			for (GraphLabel label : node.getPathKeys()) {
				paths.add(label.copy());
			}
		}

		return new GraphLabel[] {
				new GraphLabel(6, 4, GraphLabel.Action.DIRECT_ROTATION),
				new GraphLabel(6, 4, GraphLabel.Action.INDIRECT_ROTATION),
				new GraphLabel(4, 4, GraphLabel.Action.DIRECT_ROTATION),
				new GraphLabel(4, 4, GraphLabel.Action.INDIRECT_ROTATION)
		};

		// return paths.toArray(GraphLabel[]::new);
	}

	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			Node node = this.nodes.get(i);

			if (this.nodes.get(i) instanceof QuadLineGarageNode) {
				node = (QuadLineGarageNode) node;
			}

			System.out.println(node.toString());
		}
	}

	public boolean isLevelSolved() {
		for (QuadLineNode node : this.nodes) {
			if (node instanceof QuadLineGarageNode) {
				QuadLineGarageNode garage = (QuadLineGarageNode) node;
				System.out.println("Garage trouvé : " + garage);
        		System.out.println("Son contenu : " + garage.getCurrentContent());
        		System.out.println("isValid() renvoie : " + garage.isValid());
				if (!garage.isValid()) {
					return false; // Un garage n'est pas rempli correctement
				}
			}
		}
		return true; // Tous les garages sont bien remplis
	}

}