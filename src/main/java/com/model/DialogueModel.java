package com.model;

import java.util.List;

public class DialogueModel {

    private String text;
    private List<CharacterModel> visibleCharacters;
    private CharacterModel speaker;
    private DialogueModel nextDialogue;
}
