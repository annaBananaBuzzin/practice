package com.example.Bracketts;

import java.util.ArrayList;
import java.util.List;

import org.assertj.core.util.Arrays;

public class BracketMap {

    public static Bracket mapCharToBracket(Character character){
    //     return switch (character) {
    //         case '(' -> new Bracket(BracketPosition.OPEN, BracketType.ROUND);
    //         case '[' -> new Bracket(BracketPosition.OPEN, BracketType.SQUARE);
    //         case '{' -> new Bracket(BracketPosition.OPEN, BracketType.CURLY);
    //         case ')' -> new Bracket(BracketPosition.CLOSE, BracketType.ROUND);
    //         case ']' -> new Bracket(BracketPosition.CLOSE, BracketType.SQUARE);
    //         case '}' -> new Bracket(BracketPosition.CLOSE, BracketType.CURLY);
    //         default -> throw new IllegalArgumentException("Unexpected value: " + character);
    //     }
    return new Bracket(BracketPosition.OPEN, BracketType.ROUND);
    }
}
