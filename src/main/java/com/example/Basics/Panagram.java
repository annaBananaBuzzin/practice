package com.example.Basics;

import java.util.Set;

public class Panagram {

    private final String ALPHABET_STRING = "abcdefghijklmnopqrstuvwxy";

    private final Set<Character> ALPHABET;

    public Panagram(){
        this.ALPHABET = getAlphabetSet();
    }

    public boolean isPanagram(String sentence){
        WordAnalitics sentenceAnalitics = getSentenceAnalitics(sentence);
        return analiticsShowIsPanagram(sentenceAnalitics);
    }
    
    public boolean isPerfectPanagram(String sentence){
        WordAnalitics sentenceAnalitics = getSentenceAnalitics(sentence);
        if(!analiticsShowIsPanagram(sentenceAnalitics)){
            return false;
        }
        return sentenceAnalitics.getLetterMap().entrySet().stream()
        // filter to ensure character is letter is more effecient 
            .filter(entry -> Character.isLetter(entry.getKey()))
            .allMatch(entry -> entry.getValue() == 1L);
    }
    
    private WordAnalitics getSentenceAnalitics(String sentence) {
        WordAnalitics sentenceAnalitics = new WordAnalitics(sentence);
        return sentenceAnalitics;
    }

    private boolean analiticsShowIsPanagram(WordAnalitics analitics){
        return analitics.getLetters().containsAll(ALPHABET);
    }
    
    private Set<Character> getAlphabetSet(){
        return new WordAnalitics(ALPHABET_STRING).getLetters();
    }
}
