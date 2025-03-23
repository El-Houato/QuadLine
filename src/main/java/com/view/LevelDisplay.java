package com.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.SceneManager;
import com.core.Level;
import com.view.ui.LevelView;

public class LevelDisplay extends JPanel{
	private LevelView levelView;
	private MenuBarView menuBar;

	public LevelDisplay(Level level, SceneManager manager) {
		this.levelView = new LevelView(level);
        this.menuBar = new MenuBarView(manager);

        this.setLayout(new BorderLayout());
        this.add(this.menuBar, BorderLayout.NORTH);
        this.add(this.levelView, BorderLayout.CENTER);
        this.add(undoRedoPanel(level), BorderLayout.SOUTH);
	}

	private JPanel undoRedoPanel(Level level) {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
			
		ImageIcon iconUndo = new ImageIcon("assets/image/in-game-buttons/undo.png");
		JButton undo = new JButton(resizedIcon(iconUndo));
		ImageIcon iconRedo = new ImageIcon("assets/image/in-game-buttons/redo.png");
		JButton redo = new JButton(resizedIcon(iconRedo));
			
		undo.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        level.getUndoRedoModel().undoAction();
				System.out.println("Action undone!");
		    }
		});
		
		redo.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        level.getUndoRedoModel().redoAction();
				System.out.println("Action redone!");
		    }
		});
		
		buttonPanel.add(undo);
		buttonPanel.add(redo);

		return buttonPanel;
	}

	public ImageIcon resizedIcon(ImageIcon icon) {
		Image imageRedim = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon newIcon = new ImageIcon(imageRedim);
		System.out.println("Taille de l'icône undo : " + newIcon.getIconWidth() + "x" + newIcon.getIconHeight());
		return new ImageIcon(imageRedim);
	}

}
