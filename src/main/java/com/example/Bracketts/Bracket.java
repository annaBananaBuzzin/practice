package com.example.Bracketts;

public class Bracket {
    
    private BracketPosition position;
    private BracketType type;

    // public static Bracket identifyBracket(Character character){
    // }

    public Bracket(BracketPosition position, BracketType type) {
        this.position = position;
        this.type = type;
    }

    public BracketPosition getPosition() {
        return position;
    }

    public BracketType getType() {
        return type;
    }
    
}