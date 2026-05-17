package com.example.Basics;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Reverse {

	public String reverseSentenceWithReverseFunctionAndReduce(String sentence){
		String[] wordsInOrder = sentence.split(" ");
		Collections.reverse(Arrays.asList(wordsInOrder));
		return Arrays.stream(wordsInOrder)
				.reduce("", (build, element) -> build + element + " ")
				.trim();	
	}
	
	public String reverseSentenceWithReverseFunctionAndJoin(String sentence){
		List<String> listOfWords = Arrays.asList(sentence.split(" "));
		Collections.reverse(listOfWords);
		return String.join(" ", listOfWords);
				
	}
	
	public String reverseSentenceByForLoop(String sentence){
		String[] wordsInOrder = sentence.split(" ");
		String reverseSentence = ""; 
		for (String word : wordsInOrder) {
			  reverseSentence=word.concat(" " + reverseSentence);
			}
		return reverseSentence.trim();
	}
	
	public String reverseSentenceByForEach(String sentence){
		String[] wordsInOrder = sentence.split(" ");
		String reverseSentence = ""; 
		for(int place = wordsInOrder.length; place > 0; place--) {
            String nextWord = wordsInOrder[place-1];
			reverseSentence = reverseSentence.concat(nextWord + " ");
		}
		return reverseSentence.trim();
	}
}
