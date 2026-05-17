package com.example.Basics;

public class Fetch {

    public String fetchWordAtNthPlace(String sentence, int n){
        String[] wordsInOrder = sentence.split(" ");
        if(wordsInOrder.length < n){
            throw new IllegalArgumentException("Sentence too short");
        }
        return wordsInOrder[n-1];
    }

    public String fetchWordAtNthPlaceFromTheEnd(String sentence, int n){
        String[] wordsInOrder = sentence.split(" ");
        int numberOfWords = wordsInOrder.length;
        if(numberOfWords < n){
            throw new IllegalArgumentException("Sentence too short");
        }
        return wordsInOrder[numberOfWords-n-1];
    }
}
