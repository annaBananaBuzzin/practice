package com.example.Basics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class SearchTest {

    private Search underTest = new Search();

    private final String SENTENCE = "The house across the street is blue unlike the big green house";

    @Test
    void testSearchForAWord() {
       assertTrue(underTest.searchForAWord(SENTENCE, "house"));
       assertTrue(underTest.searchForAWord(SENTENCE, "House"));
       assertFalse(underTest.searchForAWord(SENTENCE, "apples"));
    }

    @Test
    void testSearchHowManyTimesAWordIsPresent() {
        assertSearchResult("house", 2); 
        assertSearchResult("the", 3); 
        assertSearchResult("apples", 0); 
    }

    private void assertSearchResult(String word, long occurences){
        assertEquals(occurences, underTest.searchHowManyTimesAWordIsPresent(SENTENCE, word));
    }
}
