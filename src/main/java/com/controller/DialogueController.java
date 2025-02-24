package com.controller;

import com.model.CharacterModel;
import com.model.DialogueModel;
import com.util.Observable;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DialogueController {
    private List<DialogueModel> dialogues;
    private int currentIndex = 0;

    public DialogueController() {
    }

    public void startDialogue(List<DialogueModel> dialogues) {
        this.dialogues = dialogues;
        currentIndex = 0;
        showDialogue();
    }

    public void nextDialogue() {
        if (currentIndex < dialogues.size() - 1) {
            currentIndex++;
            showDialogue();
        } else {
            endDialogue();
        }
    }

    public void previousDialogue() {
        if (currentIndex > 0) {
            currentIndex--;
            showDialogue();
        }
    }

    public void skipDialogue() {
        currentIndex = dialogues.size() - 1;
        showDialogue();
    }

    public void endDialogue() {
        System.out.println("Fin du dialogue.");
    }

    private void showDialogue() {
        DialogueModel currentDialogue = dialogues.get(currentIndex);
        System.out.println(currentDialogue.getSpeaker() + ": " + currentDialogue.getQuote());

        // Affiche les personnages visibles
        currentDialogue.getVisibleCharacters().forEach(character -> {
            System.out.println("Personnage visible : " + character.getName());
        });

        // Si un dialogue suivant existe, afficher un prompt de suite
        if (currentDialogue.getNextDialogue() != null) {
            System.out.println("Appuyez sur 'N' pour passer au dialogue suivant.");
        }
    }

    public void makeChoice(int choiceIndex) {
        if (choiceIndex >= 0 && choiceIndex < dialogues.size()) {
            DialogueModel choice = dialogues.get(choiceIndex);
            currentIndex = dialogues.indexOf(choice);
            showDialogue();
        }
    }

    public void update(Observable o, Object arg, String action) {
        if ("NEXT".equals(action)) {
            nextDialogue();
        } else if ("PREVIOUS".equals(action)) {
            previousDialogue();
        } else if ("SKIP".equals(action)) {
            skipDialogue();
        }
    }

    public static void main(String[] args) {
        // Création de quelques expressions sous forme de texte pour les personnages
        HashMap<String, String> alexExpressions = new HashMap<>();
        alexExpressions.put("happy", "Sourire");
        alexExpressions.put("sad", "Triste");

        HashMap<String, String> camilleExpressions = new HashMap<>();
        camilleExpressions.put("happy", "Content");
        camilleExpressions.put("surprised", "Surpris");

        // Création de personnages
        CharacterModel alex = new CharacterModel("Alex Morel", alexExpressions);
        CharacterModel camille = new CharacterModel("Camille Renaud", camilleExpressions);

        // Création de dialogues
        DialogueModel dialogue1 = new DialogueModel(
                "1", 
                "Alex: Salut Camille, comment ça va ?", 
                Arrays.asList(camille), 
                alex
        );
        
        DialogueModel dialogue2 = new DialogueModel(
                "2", 
                "Camille: Ça va bien, et toi ?", 
                Arrays.asList(alex), 
                camille
        );
        
        DialogueModel dialogue3 = new DialogueModel(
                "3", 
                "Alex: Bien, merci de demander !", 
                Arrays.asList(camille), 
                alex
        );
        
        // Lier les dialogues entre eux
        dialogue1.setNextDialogue(dialogue2);
        dialogue2.setNextDialogue(dialogue3);

        // Création du contrôleur de dialogue
        DialogueController dialogueController = new DialogueController();
        
        // Démarrer le dialogue avec la liste de dialogues
        List<DialogueModel> dialogues = Arrays.asList(dialogue1, dialogue2, dialogue3);
        dialogueController.startDialogue(dialogues);
        
        // Tester l'enchaînement des dialogues avec un appel à "nextDialogue"
        dialogueController.nextDialogue(); // Passe au dialogue suivant
        dialogueController.nextDialogue(); // Passe au dialogue suivant
        dialogueController.previousDialogue(); // Retourne au dialogue précédent
        
        // Fin du dialogue
        dialogueController.endDialogue();
    }
}
