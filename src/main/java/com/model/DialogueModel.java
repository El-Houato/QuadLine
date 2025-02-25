package com.model;

import java.util.List;

public class DialogueModel {

    private String id;
    private String text;

    private List<CharacterModel> visibleCharacters;
    private CharacterModel speaker;
    private DialogueModel nextDialogue;
    
    private DialogueModel skipTo;
    private boolean isImportant;
    private int displayDuration;

    public DialogueModel(String id, String text, List<CharacterModel> visibleCharacters, CharacterModel speaker) {
        this.id = id;
        this.text = text;
        this.visibleCharacters = visibleCharacters;
        this.speaker = speaker;
        this.isImportant = false;
        this.displayDuration = -1; // -1 = pas de limite de temps
    }

    public String getId() {
        return id;
    }

    public String getSpeaker() {
        return speaker.getName();
    }

    public String getQuote() {
        return text;
    }

    public List<CharacterModel> getVisibleCharacters() {
        return visibleCharacters;
    }

    public DialogueModel getNextDialogue() {
        return nextDialogue;
    }

    public void setNextDialogue(DialogueModel nextDialogue) {
        this.nextDialogue = nextDialogue;
    }

    public DialogueModel getSkipTo() {
        return skipTo;
    }

    public void setSkipTo(DialogueModel skipTo) {
        this.skipTo = skipTo;
    }

    public boolean isImportant() {
        return isImportant;
    }

    public void setImportant(boolean isImportant) {
        this.isImportant = isImportant;
    }

    public int getDisplayDuration() {
        return displayDuration;
    }

    public void setDisplayDuration(int displayDuration) {
        this.displayDuration = displayDuration;
    }
}
