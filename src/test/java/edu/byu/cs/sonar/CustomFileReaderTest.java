package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }



    @Test
    void testToStringInitial() {
        assertEquals(" 0", sut.toString(), "Empty sentence and zero count");
    }

    @Test
    void testToStringAfterReading() throws FileNotFoundException {
        sut.setNewSentence("Hi");
        sut.howManyWordsInFile();
        assertEquals("Hi 4", sut.toString());
    }

    @Test
    void testHashCode() throws FileNotFoundException {
        sut.setNewSentence("5");
        sut.howManyWordsInFile(); // count = 4
        assertEquals(5 * 4 * 3, sut.hashCode());
    }

    @Test
    void testHashCodeNonNumericSentenceThrows() {
        // newSentence is "" by default, which is not a valid integer
        assertThrows(NumberFormatException.class, () -> sut.hashCode());
    }

    @Test
    void testEqualsSameState() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        assertEquals(sut, other);
    }

    @Test
    void testEqualsDifferentClass() {
        assertNotEquals(sut, "readMe1.txt");
    }

    @Test
    void testEqualsDifferentSentence() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Different");
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsDifferentCount() throws FileNotFoundException {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.howManyWordsInFile();
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsDifferentPath() {
        CustomFileReader other = new CustomFileReader("readMe2.txt");
        assertNotEquals(sut, other);
    }

    @Test
    void testFindNewWordNotFoundThrows() {
        assertThrows(NoSuchElementException.class, () -> sut.findNewWord("ZZZ"));
    }

    @Test
    void testReturnThatWordPastEndThrows() {
        assertThrows(NoSuchElementException.class, () -> sut.returnThatWord(100));
    }

    @Test
    void testMissingFileThrows() {
        CustomFileReader bad = new CustomFileReader("doesNotExist.txt");
        assertThrows(FileNotFoundException.class, bad::howManyWordsInFile);
    }
}