package com.example.Bracketts;

import java.util.Stack;

public class BalanceBracketsService {

    public boolean areBracketsBalanced(String brackets){
        Bracket[] bracketsAsObject = (Bracket[]) brackets.chars().mapToObj(c -> (char) c)
        .map(bracket -> BracketMap.mapCharToBracket(bracket))
        .toArray();

        Stack<Bracket> openBrackets = new Stack();
        // check each element 
        // if open add
        // if closed 
            // check if last open is match 
            // match yaah
            // not match false 
        
        return false; 
    }

    
}
