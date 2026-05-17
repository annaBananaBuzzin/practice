package com.example.Basics;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordAnalitics {

    private String word;

    private Map<Character, Long> letterMap; 

    public WordAnalitics(String word){
        this.word = word;
        this.letterMap = getWordAnalitics(word.toLowerCase());
    }

    public String getWord(){ return word; }

    public Map<Character, Long> getLetterMap(){ return letterMap; }

    // These should be in a helper class 
    public boolean areAnagrams(WordAnalitics comparisonWordAnalitics){
        return letterMap.equals(comparisonWordAnalitics.getLetterMap());
    }

    public Set<Character> getLetters(){
        return letterMap.keySet();
    }

    private Map<Character, Long> getWordAnalitics(String word){
        return word.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

}
