package com.example.Basics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ReverseTest {

    private Reverse underTest = new Reverse();

    String sentence = "the cat jumped on to the counter";
	String reversedSentence = "counter the to on jumped cat the";
	

	@Test
	void testReverseSentenceWithReverseFunctionAndReduce() {
		String ans = underTest.reverseSentenceWithReverseFunctionAndReduce(sentence);
		assertEquals(reversedSentence, ans);
	}
	
	@Test
	void testReverseSentenceWithReverseFunctionAndJoin() {
		String ans = underTest.reverseSentenceWithReverseFunctionAndJoin(sentence);
		assertEquals(reversedSentence, ans);
	}

	
	@Test
	void testReverseSentenceByForLoop() {
		String ans = underTest.reverseSentenceByForLoop(sentence);
		assertEquals(reversedSentence, ans);
	}

	
	@Test
	void testReverseSentenceByForEach() {
		String ans = underTest.reverseSentenceByForEach(sentence);
		assertEquals(reversedSentence, ans);
	}
}
