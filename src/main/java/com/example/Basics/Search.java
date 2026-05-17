package com.example.Basics;

import java.util.Arrays;

public class Search {

    public boolean searchForAWord(String sentence, String word){
        return sentence.toLowerCase().contains(word.toLowerCase());
    }

    public long searchHowManyTimesAWordIsPresent(String sentence, String word){
        return Arrays.asList(sentence.split(" ")).stream()
        .filter((checkingWord) -> checkingWord.equalsIgnoreCase(word))
        .count();
    }

}
