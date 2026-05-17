package com.example.Basics;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class PanagramTest {

    private Panagram underTest = new Panagram();

    @Test
    void testIsPanagram() {
        assertTrue(underTest.isPanagram("The quick brown fox jumps over the lazy dog."));
        assertFalse(underTest.isPanagram("The brown fox jumps over the dog."));
    }

    @Test
    void testIsPerfectPanagram() {
        assertTrue(underTest.isPerfectPanagram("Mr. Jock, TV quiz Ph.D., bags few lynx."));
        assertFalse(underTest.isPerfectPanagram("The quick brown fox jumps over the lazy dog."));
        assertFalse(underTest.isPerfectPanagram("The brown fox jumps over the dog."));
    }
}
