package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void spellCheckerWordCount() {
		SpellChecker checker = new SpellChecker();

		int words = checker.getNumberOfWords();

		assertEquals(0, words)
	}

	@Test
	void spellCheckerIncreaseWordCount() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void spellCheckerDuplicateCount() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("hello");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}
	
	@Test
	void spellCheckerProperWord() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		boolean isWord = checker.isWord("hello");

		assertTrue(isWord);
	}

	@Test
	void spellCheckerImproperWord() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		boolean isWord = checker.isWord("hlleo");
		assertFalse(isWord);
	}

	@Test
	void spellCheckerIgnoreCase() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		boolean isWord = checker.isWord("HeLLo");
		assertTrue(isWord);
	}

	@Test
	void spellCheckerSuggestWord() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("bank");
		checker.addWord("cat");
		String suggested = checker.suggestWord("bamk");

		assertEquals("bank", suggested);
	}

	@Test
	void spellCheckerSuggestOriginal() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("bank");
		checker.addWord("cat");
		String suggested = checker.suggestWord("bank");

		assertEquals("bank", suggested);
	}

	@Test
	void spellCheckerRemoveWord() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("bank");
		checker.removeWord("bank");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void spellCheckerLetterCount() {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		int words = checker.getNumberOfLetters("hello");

		assertEquals(5, words);
	}

	@Test
	void spellCheckerIgnoreSpaces()) {
		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		boolean isWord = checker.isWord(" hello  ");

		assertTrue(isWord);
	}
}
