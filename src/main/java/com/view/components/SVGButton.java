package com.view.components;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.io.File;
import java.net.URL;

import javax.swing.JButton;

import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGException;
import com.kitfox.svg.SVGUniverse;

public class SVGButton extends JButton {
    private SVGDiagram svgDiagram;

    public SVGButton(String svgPath) {
        super(); // Appelle le constructeur de JButton

        // Vérifier si le fichier existe
        File svgFile = new File(svgPath);
        if (!svgFile.exists()) {
            throw new RuntimeException("Fichier SVG introuvable : " + svgPath);
        }

        // Charger l'image SVG
        try {
            SVGUniverse svgUniverse = new SVGUniverse();
            URL svgURL = svgFile.toURI().toURL();
            svgDiagram = svgUniverse.getDiagram(svgUniverse.loadSVG(svgURL));
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du chargement du fichier SVG : " + svgPath, e);
        }

        // Définir la taille du bouton
        setPreferredSize(new Dimension(80, 80));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (svgDiagram != null) {
            Graphics2D g2d = (Graphics2D) g;
            try {
                svgDiagram.render(g2d);
            } catch (SVGException e) {
                throw new RuntimeException("Erreur de Chargement du SVG" + e);
            }
        }
    }
}
