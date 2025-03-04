package com.view.components;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import javax.swing.*;

import java.awt.*;

/**
 * Classe représentant l'affichage graphique d'un segment sur une tuile.
 * Chaque segment peut être positionné sur un des bords de la tuile (UP, DOWN, LEFT, RIGHT).
 * 
 * Cette classe hérite de {@link JPanel} et utilise {@link Graphics2D} pour dessiner le segment.
 */
public class SegmentComponent extends JPanel{
    private Segment segment;
    private SegmentPosition position;
    private int cellSize;

    public enum SegmentPosition {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructeur de la vue d'un segment.
     *
     * @param segment  Le segment à afficher.
     * @param position La position du segment sur la tuile.
     * @param cellSize La taille de la cellule dans la grille.
     */
    public SegmentComponent(Segment segment, SegmentPosition position, int cellSize){
        this.segment = segment;
        this.position = position; 
        this.cellSize=cellSize;
        this.setOpaque(false) ;
        setSegmentBounds(cellSize);
    }

    /**
     * Méthode de rendu du segment. Dessine une ligne selon sa position et son type.
     *
     * @param g L'objet {@link Graphics} utilisé pour le dessin.
     */
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if (segment == null) {
            System.out.println("[DEBUG] : This segment is null");
            return;
        }
        System.out.println("[DEBUG] : This segment is not null, drawing segment ...");
        Graphics2D g2d = (Graphics2D) g; 
        g2d.setStroke(new BasicStroke(segment.isHeavy() ? 6 : 3));
        g2d.setColor(getColorForType(segment.getType()));

        int w = getWidth();
        int h = getHeight();

        int padding = 20;

        switch (position) {
            case RIGHT:
                g2d.drawLine(w / 2, h-padding, w / 2, padding);
                this.setBounds(cellSize - 5, 0, 5, cellSize);
                break;
            case LEFT:
                g2d.drawLine(w / 2, padding, w / 2, h-padding);
                this.setBounds(0, 0, 5, cellSize); 
                break;
            case UP:
                g2d.drawLine(padding, h / 2, w-padding, h / 2);
                this.setBounds(0, 0, cellSize, 5); 
                break;
            case DOWN:
                g2d.drawLine(padding, h / 2, w-padding, h / 2);
                this.setBounds(0, cellSize - 5, cellSize, 5); 
                break;
        }
    }

    /**
     * Retourne la couleur associée au type de segment.
     *
     * @param type Le type de segment ({@link SegmentType}).
     * @return La couleur correspondant au type du segment.
     */
    private Color getColorForType(SegmentType type) {
        switch (type) {
            case ONE: return Color.RED;
            case TWO: return Color.BLUE;
            case THREE: return Color.GREEN;
            default: return Color.BLACK;
        }
    }

    public void setSegment(Segment segment){
        this.segment = segment;
        repaint();
    }

    /**
     * Définit la position et la taille de la vue du segment dans la cellule.
     *
     * @param cellSize La taille de la cellule contenant le segment.
     */
    public void setSegmentBounds(int cellSize) {
        int segmentSize = cellSize / 2;
        int offset = (cellSize - segmentSize) / 2;
    
        switch (position) {
            case UP:
                this.setBounds(offset, 0, segmentSize, segmentSize);
                break;
            case DOWN:
                this.setBounds(offset, cellSize - segmentSize, segmentSize, segmentSize);
                break;
            case LEFT:
                this.setBounds(0, offset, segmentSize, segmentSize);
                break;
            case RIGHT:
                this.setBounds(cellSize - segmentSize, offset, segmentSize, segmentSize);
                break;
        }
    }    
    
}