package com.example.Basics;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Anagram {

    public boolean areAnagrams(String wordA, String wordB){
        if(wordA.length() != wordB.length()){
            return false;
        }
        
        WordAnalitics wordAAnalitics = new WordAnalitics(wordA);
        WordAnalitics wordBAnalitics = new WordAnalitics(wordB);

        return wordAAnalitics.areAnagrams(wordBAnalitics);
    }

    public Collection<List<String>> groupAnagrams(List<String> words){ 
        return words.stream()
        .map(word -> new WordAnalitics(word))
        .collect(Collectors.groupingBy(WordAnalitics::getLetterMap, Collectors.mapping(WordAnalitics::getWord, Collectors.toList())))
        .values();
    }

}
