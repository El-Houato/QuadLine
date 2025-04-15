package com.view.components;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.io.File;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGException;
import com.kitfox.svg.SVGUniverse;

public class SVGButton extends JButton {
    private SVGDiagram svgDiagram;

    public SVGButton(String svgPath) {
        super();
        setPreferredSize(new Dimension(84, 104)); // Taille par défaut du bouton plus grande
        setBorderPainted(false); // Supprimer les bordures
        setContentAreaFilled(false); // Supprimer le remplissage du contenu
        setFocusPainted(false); // Supprimer le focus
        setOpaque(false); // Rendre le bouton transparent
        loadSVG(svgPath);
    }

    private void loadSVG(String svgPath) {
        File svgFile = new File(svgPath);
        if (!svgFile.exists()) {
            throw new RuntimeException("Fichier SVG introuvable : " + svgPath);
        }

        try {
            SVGUniverse svgUniverse = new SVGUniverse();
            URL svgURL = svgFile.toURI().toURL();
            svgDiagram = svgUniverse.getDiagram(svgUniverse.loadSVG(svgURL));
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du chargement du fichier SVG : " + svgPath, e);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (svgDiagram != null) {
            Graphics2D g2d = (Graphics2D) g.create();

            // Dimensions actuelles du bouton
            int buttonWidth = getWidth();
            int buttonHeight = getHeight();

            // Dimensions originales du SVG
            float svgWidth = svgDiagram.getWidth();
            float svgHeight = svgDiagram.getHeight();

            // Calcul du facteur d'échelle en conservant le ratio
            float scaleFactor = Math.min(buttonWidth / svgWidth, buttonHeight / svgHeight);

            // Centrage
            float xOffset = (buttonWidth - svgWidth * scaleFactor) / 2;
            float yOffset = (buttonHeight - svgHeight * scaleFactor) / 2;

            // Appliquer la transformation
            g2d.translate(xOffset, yOffset);
            g2d.scale(scaleFactor, scaleFactor);

            try {
                svgDiagram.render(g2d);
            } catch (SVGException e) {
                throw new RuntimeException("Erreur de rendu du SVG", e);
            }

            g2d.dispose();
        }
    }
    
    public void setIcon(String svgPath) {
        loadSVG(svgPath);
        repaint();
    }

}