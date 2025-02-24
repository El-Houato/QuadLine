package com.model;

import java.util.Map;

public class CharacterModel {
    private String name;
    private Map<String, String> expressions; // Les expressions sous forme de texte ou autres

    // Constructeur pour initialiser les valeurs
    public CharacterModel(String name, Map<String, String> expressions) {
        this.name = name;
        this.expressions = expressions;
    }

    // Getter pour le nom du personnage
    public String getName() {
        return name;
    }

    // Méthode pour obtenir une expression spécifique du personnage
    public String getExpression(String expression) {
        return expressions.get(expression);
    }

    // Optionnel : Setter pour mettre à jour les expressions
    public void setExpressions(Map<String, String> expressions) {
        this.expressions = expressions;
    }
}
