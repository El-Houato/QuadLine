package com.ui;

import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LevelPanel extends JPanel {
	private Level level;
	private JButton[][] buttons;

	public LevelPanel(Level level) {
		this.level = level;
		int size = level.getSize();
		this.buttons = new JButton[size][size];

		this.setLayout(new GridLayout(size, size));

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				Tile tile = level.getTile(i, j);
				JButton button = new JButton();
				
				if (tile != null) {
					button.setIcon(resizeImageIcon(tile.getIcon(), button));
					button.setText("Pos: ( "+ i * 2 + ", "+ j * 2 + " )");
					System.out.println("Tile Type : " + tile.getType());
				} else {
					button.setEnabled(false);
				}

				buttons[i][j] = button;
				this.add(button);
			}
		}
	}

	//Getters:
	public JButton[][] getButtons() {
		return this.buttons;
	}
	public Level getLevel() {
		return this.level;
	}

	public void refresh() {
		for (int i = 0; i < buttons.length; i++) {
			for (int j = 0; j < buttons[i].length; j++) {
				Tile tile = level.getTile(i, j);
				Node node = level.getGraph().getNodeByCoords(i * 2, j * 2);
	
				if (node == null) {
					System.out.println("⚠️ No Node at (" + (i * 2) + ", " + (j * 2) + ")");
					continue;
				}
	
				Segment segment = node.getCurrentSegment();
				if (segment == null) {
					System.out.println("ℹ️ No Segment at Node (" + (i * 2) + ", " + (j * 2) + ")");
				} else {
					System.out.println("✅ Segment found at Node (" + (i * 2) + ", " + (j * 2) + "): " + getSegmentSymbol(segment));
				}
	
				if (tile != null && segment != null) {
					buttons[i][j].setText(getSegmentSymbol(segment));
				} else {
					buttons[i][j].setText("");
				}
			}
		}
		this.repaint();
	}
	

	private String getSegmentSymbol(Segment segment) {
		switch (segment.getType()) {
			case ONE: return "●";
			case TWO: return "◆";
			case THREE: return "■";
			default: return "○";
		}
	}

	public static ImageIcon resizeImageIcon(ImageIcon icon, JButton button) {
        int width = (int) (button.getWidth() * 0.5);  
        int height = (int) (button.getHeight() * 0.5); 

        if (width <= 0 || height <= 0) {
            return icon; 
        }

        Image image = icon.getImage();
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }
}
