package com.example.Basics;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AnagramTest {

    private Anagram underTest = new Anagram();

    @Test
    void testAreAnagrams() {
       assertTrue(underTest.areAnagrams("listen", "silent"));
       assertTrue(underTest.areAnagrams("binary", "brainy"));
       assertTrue(underTest.areAnagrams("Paris", "pairs"));
       assertFalse(underTest.areAnagrams("orange", "pears"));
       assertFalse(underTest.areAnagrams("car", "mat"));

    }


    @Test
    void testGroupAnagrams() {
        List<String> words = Arrays.asList("tar", "rat", "art", "meats", "steam");
        List<String> anagramListA = Arrays.asList("tar", "rat", "art");
        List<String> anagramListB = Arrays.asList("meats", "steam");
        Collection<List<String>> result = underTest.groupAnagrams(words);

        assertThat(result).hasSize(2)
        .satisfiesExactlyInAnyOrder(
            anagrams -> {assertThat(anagrams.containsAll(anagramListA));},
            anagrams -> {assertThat(anagrams.containsAll(anagramListB));}
        );
    }

    @Test
    void testGroupAnagramsWithNoAnagrams() {
        List<String> words = Arrays.asList("tar", "rat", "art", "meats", "steam", "cat", "mat");
        List<String> anagramListA = Arrays.asList("tar", "rat", "art");
        List<String> anagramListB = Arrays.asList("meats", "steam");
        List<String> anagramListC = Arrays.asList("cat");
        List<String> anagramListD = Arrays.asList("mat");

        Collection<List<String>> result = underTest.groupAnagrams(words);

        assertThat(result).hasSize(4)
        .satisfiesExactlyInAnyOrder(
            anagrams -> {assertThat(anagrams.containsAll(anagramListA));},
            anagrams -> {assertThat(anagrams.containsAll(anagramListB));},
            anagrams -> {assertThat(anagrams.containsAll(anagramListC));},
            anagrams -> {assertThat(anagrams.containsAll(anagramListD));}
            );
    }
    @Test
    void testGroupAnagramsNotCaseSensitive() {
        List<String> words = Arrays.asList("tar", "Rat", "art", "meats", "steam");
        List<String> anagramListA = Arrays.asList("tar", "Rat", "art");
        List<String> anagramListB = Arrays.asList("meats", "steam");
        Collection<List<String>> result = underTest.groupAnagrams(words);

        assertThat(result).hasSize(2)
        .satisfiesExactlyInAnyOrder(
            anagrams -> {assertThat(anagrams.containsAll(anagramListA));},
            anagrams -> {assertThat(anagrams.containsAll(anagramListB));}
        );
    }

}
