package com.view.components;

import com.core.graph.QuadLineGarageNode;
import com.core.segments.Segment;
import com.core.segments.SegmentType;

import javax.swing.*;

import java.awt.*;

public class GarageComponent extends JPanel{

    private QuadLineGarageNode garage;
    private GaragePosition position;
    private int cellSize;

    public enum GaragePosition {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructeur de la vue d'un segment.
     *
     * @param garage  Le garage à afficher.
     * @param position La position du garage dans la tuile.
     * @param cellSize La taille de la cellule dans la grille.
     */
    public GarageComponent(QuadLineGarageNode garage, GaragePosition position, int cellSize){
        this.garage = garage;
        this.position = position; 
        this.cellSize=cellSize;
        this.setOpaque(false) ;
        setContentBounds(cellSize);
    }

    /**
     * Méthode de rendu du garage. Dessine une ligne selon sa position et son type.
     *
     * @param g L'objet {@link Graphics} utilisé pour le dessin.
     */
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if (garage == null) {
            System.out.println("[DEBUG] : This garage is null");
            return;
        }
        System.out.println("[DEBUG] : This garage is not null, drawing segment ...");
        Graphics2D g2d = (Graphics2D) g;
        
        //! Peut être a manipuler plus tard
        // g2d.setStroke(new BasicStroke(garage.isHeavy() ? 6 : 3));
        // g2d.setColor(getColorForType(garage.getType()));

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
     * @param type Le type de garage ({@link SegmentType}).
     * @return La couleur correspondant au type du garage.
     */
    // private Color getColorForType(QuadLineGarageNode type) {
    //     switch (type) {
    //         case ONE: return Color.RED;
    //         case TWO: return Color.BLUE;
    //         case THREE: return Color.GREEN;
    //         default: return Color.BLACK;
    //     }
    // }

    public void setContent(Segment segment){
        // this.segment = segment;
        // repaint();
    }

    /**
     * Définit la position et la taille de la vue du segment dans la cellule.
     *
     * @param cellSize La taille de la cellule contenant le segment.
     */
    public void setContentBounds(int cellSize) {
        int garage = cellSize / 2;
        int offset = (cellSize - garage) / 2;
    
        switch (position) {
            case UP:
                this.setBounds(offset, 0, garage, garage);
                break;
            case DOWN:
                this.setBounds(offset, cellSize - garage, garage, garage);
                break;
            case LEFT:
                this.setBounds(0, offset, garage, garage);
                break;
            case RIGHT:
                this.setBounds(cellSize - garage, offset, garage, garage);
                break;
        }
    }    
    
}