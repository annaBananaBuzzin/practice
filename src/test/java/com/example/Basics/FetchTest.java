package com.example.Basics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class FetchTest {

    private Fetch underTest = new Fetch();

    private final String SENTENCE = "The house across the street is blue";

    @Test
    void testFetchWordAtNthPlace() {
        String secondPlace = underTest.fetchWordAtNthPlace(SENTENCE, 2);
        String thirdPlace = underTest.fetchWordAtNthPlace(SENTENCE, 3);
        String sixthPlace = underTest.fetchWordAtNthPlace(SENTENCE, 6);
        assertEquals("house", secondPlace);
        assertEquals("across", thirdPlace);
        assertEquals("is", sixthPlace);
    }

    @Test
    void testFetchWordAtNthPlaceWillThrowIfHasNoPlace() {
        assertThrows(IllegalArgumentException.class, 
        () -> underTest.fetchWordAtNthPlace(SENTENCE, 12));
    }

    @Test
    void testFetchWordAtNthPlaceFromTheEnd() {
        String theEnd = underTest.fetchWordAtNthPlaceFromTheEnd(SENTENCE, 0);
        String oneIn = underTest.fetchWordAtNthPlaceFromTheEnd(SENTENCE, 1);
        String sixthIn = underTest.fetchWordAtNthPlaceFromTheEnd(SENTENCE, 6);
        assertEquals("blue", theEnd);
        assertEquals("is", oneIn);
        assertEquals("The", sixthIn);
    }

    @Test
    void testFetchWordAtNthPlaceFromTheEndThrowsIfHasNoPlace() {
        assertThrows(IllegalArgumentException.class, 
        () -> underTest.fetchWordAtNthPlaceFromTheEnd(SENTENCE, 12));
    }
}
