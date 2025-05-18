package com.core;

import com.core.graph.QuadLineGraph;
import com.util.graph.GraphLabel;

import java.util.concurrent.ExecutorService; // Interface
import java.util.concurrent.Executors;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ConcurrentHashMap;

import java.util.List; // Interface
import java.util.ArrayList;
import java.util.Map; // Interface

import java.lang.InterruptedException;
import java.util.concurrent.ExecutionException;

// JTree
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.DefaultMutableTreeNode;

// For JTree
import javax.swing.*;

public final class QuadLineBacktracking {
	// Memoisation var
	private final Map<String, ArrayList<GraphLabel>> memo = new ConcurrentHashMap<>();

	private final ExecutorService executor; // Used to execute eahc thread
	private ArrayList<GraphLabel> bestSolution;
	private final Object lock = new Object();

	private AtomicInteger paths;

	// To synchronisly elagate recursion tree
	private final AtomicInteger bestDepthSoFar;

	private final QuadLineGraph graph;

	// JTree Components
	private final DefaultMutableTreeNode rootNode;
	private final DefaultTreeModel treeModel;
	private final JTree tree;

	public QuadLineBacktracking(QuadLineGraph graph) {
		this.graph = graph;

		this.executor = Executors.newCachedThreadPool();
		this.bestDepthSoFar = new AtomicInteger(Integer.MAX_VALUE);
		this.bestSolution = null;

		this.paths = new AtomicInteger(0);

		this.rootNode = new DefaultMutableTreeNode("Start (DOWN-LEFT on RIGHT side)");
		this.treeModel = new DefaultTreeModel(rootNode);
		this.tree = new JTree(treeModel);

		// showTreeWindow();
	}

	private void showTreeWindow() {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("Backtracking Tree");
			frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
			frame.setSize(400, 600);
			frame.add(new JScrollPane(tree));
			frame.setVisible(true);
		});
	}

	// Synchronized
	private ArrayList<GraphLabel> synchronizedBacktrack(ArrayList<GraphLabel> currentPath, int depth,
			DefaultMutableTreeNode parentNode) {
		ArrayList<GraphLabel> best = null;

		final GraphLabel[] paths;

		// Synchronized because the possible moves depends of the current segments
		// positions, which always move because of threading...
		synchronized (this.graph) {
			paths = this.graph.getPossibleMoves(currentPath);
		}

		for (GraphLabel path : paths) {
			// Creates new path node
			DefaultMutableTreeNode subRoot = new DefaultMutableTreeNode(path.toString());

			currentPath.add(path);

			this.paths.addAndGet(1);

			ArrayList<GraphLabel> candidate = this.backtrack(currentPath, depth - 1, subRoot);

			if (candidate != null) {
				try {
					if (best == null || candidate.size() < best.size()) {
						best = candidate;

						this.bestDepthSoFar.set(best.size());
					}
				} catch (Exception e) {
					e.printStackTrace();

				}
			}

			currentPath.remove(currentPath.size() - 1);

			// Add node to parent node
			parentNode.add(subRoot);
		}

		return best;
	}

	// Asynchronized
	private ArrayList<GraphLabel> asynchronizedBacktrack(ArrayList<GraphLabel> currentPath, int depth,
			DefaultMutableTreeNode parentNode) {
		ArrayList<Callable<ArrayList<GraphLabel>>> tasks = new ArrayList<>();

		final GraphLabel[] paths;

		// Synchronized because the possible moves depends of the current segments
		// positions, which always move because of threading...
		synchronized (this.graph) {
			paths = this.graph.getPossibleMoves(currentPath);
		}

		// Normally impossible
		if (paths == null || paths.length == 0) {
			return this.bestSolution;
		}

		for (GraphLabel path : paths) {
			// Creates new path node
			DefaultMutableTreeNode subRoot = new DefaultMutableTreeNode(path.toString());

			final ArrayList<GraphLabel> newPath = new ArrayList<>(currentPath);
			newPath.add(path);

			this.paths.addAndGet(1);

			// Stores a new task (tree branch) to explore
			tasks.add(() -> this.backtrack(newPath, depth - 1, subRoot));
			parentNode.add(subRoot);
		}

		try {
			// Executes all precedent tasks
			List<Future<ArrayList<GraphLabel>>> results = this.executor.invokeAll(tasks);

			for (Future<ArrayList<GraphLabel>> result : results) {
				ArrayList<GraphLabel> solution = null;

				// In case of the backtracking returns null
				try {
					solution = result.get();
				} catch (InterruptedException e) {
					// Restore interruption state
					Thread.currentThread().interrupt();
					e.printStackTrace();
				} catch (ExecutionException e) {
					e.printStackTrace();
				}

				if (solution == null)
					continue;

				// Synchronized to not override the best solution by a worse one
				synchronized (this.lock) {
					if (this.bestSolution == null || solution.size() < this.bestSolution.size()) {
						this.bestSolution = solution;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return this.bestSolution;
	}

	/**
	 * Implements backtracking algorithm to solve any level with the best solution.
	 * The best solution is defined by its size. A shorter solution is better than
	 * a longer one.
	 * It also uses memoisation making research lighter in terms of calculus and
	 * getPossibleMoves() method to search all the moves having an impact on the
	 * game.
	 * Moreover, it uses synchronous and asynchronous searching for more efficiency.
	 * 
	 * @param currentPath ArrayList<GraphLabel>
	 * @param depth       int (maximum recursion depth)
	 * 
	 * @return ArrayList<GraphLabel> (solution, can be null)
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-05-07
	 * 
	 * @see QuadLineGraph#getPossibleMoves()
	 */
	private ArrayList<GraphLabel> backtrack(ArrayList<GraphLabel> currentPath, int depth,
			DefaultMutableTreeNode parentNode) {
		// Checks if the maximum depth recursion is reached
		if (depth < 0) {
			return null;
		}

		// Checks if the current recursion is greater than the best solution found
		if (currentPath.size() >= this.bestDepthSoFar.get()) {
			return null;
		}

		if (this.bestDepthSoFar.get() != Integer.MAX_VALUE) {
			if (depth + currentPath.size() < this.bestDepthSoFar.get()) {
				return null;
			}
		}

		// MEMOISATION: Store the current solution
		// TODO: Make it work to be usefull (not like this)
		final String key = generateKey(currentPath);

		// Skip redundant work

		// if (memo.containsKey(key)) {
		// ArrayList<GraphLabel> cached = memo.get(key);
		// if (cached != null) return cached;
		// }

		// Synchronized because graph CANNOT be modified twice at same time
		synchronized (graph) {
			if (graph.isValidSolution(currentPath)) {
				int solutionSize = currentPath.size();

				if (solutionSize < this.bestDepthSoFar.get()) {
					// Synchronized to store the new best solution without
					// overriding it with a worse one by concurrency
					synchronized (lock) {
						if (this.bestSolution == null || solutionSize < bestSolution.size()) {
							this.bestSolution = new ArrayList<>(currentPath);
							this.bestDepthSoFar.set(solutionSize); // Update max recursion depth to a smaller one
						}
					}
				}

				// Makes a copy to avoid the same object to be modified
				ArrayList<GraphLabel> solution = new ArrayList<>(currentPath);
				// if (key != null && solution != null) {
				// memo.put(key, solution);
				// }
				return solution;
			}
		}

		ArrayList<GraphLabel> best;
		/*
		 * 7 is an arbitrary empirically choosen value (20 secs for level 7).
		 * At 8 we reach more than 2 minutes and 30 secs and from 6 to 2 we reach:
		 * 30, 40, 50 and more than 2 minutes 30 secs...
		 * So... 7 is the best !
		 */
		if (depth < 7) {
			// Synchronized backtrack
			best = this.synchronizedBacktrack(currentPath, depth, parentNode);
		} else {
			// Asynchronized backtrack
			best = this.asynchronizedBacktrack(currentPath, depth, parentNode);
		}

		// memo.put(key, best);

		return best;
	}

	private String generateKey(ArrayList<GraphLabel> path) {
		StringBuilder sb = new StringBuilder();

		for (GraphLabel label : path) {
			sb.append(label.getId()).append("-");
		}

		return sb.toString();
	}

	/**
	 * Solves any level with backtracking using the above method.
	 * 
	 * @param depth int (maximum recursion depth)
	 * 
	 * @return GraphLabel[] (solution, sometimes empty but never null)
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-05-07
	 * 
	 * @see Level#backtrack()
	 */
	public GraphLabel[] solve(int depth) {
		// this.isBacktrackingRunning = true;

		if (this.graph.isValid())
			return new GraphLabel[0];

		if (depth < 1)
			return new GraphLabel[0];

		ArrayList<GraphLabel> solution = this.backtrack(new ArrayList<>(), depth, this.rootNode);

		System.out.println("Paths explored: " + this.paths.get());
		System.out.println(solution.size());

		// this.isBacktrackingRunning = false;
		this.shutdown(); // DO NOT REMOVE: avoid memory leaks
		return (solution != null) ? solution.toArray(new GraphLabel[0]) : new GraphLabel[0];
	}

	public void shutdown() {
		executor.shutdown();
	}
}