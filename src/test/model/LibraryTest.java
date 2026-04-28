package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class LibraryTest {
    private Library testLibrary;

    @BeforeEach
    void runBefore() {
        testLibrary = new Library("My Library");
    }

    @Test 
    void testConstructor() {
        assertEquals(true, testLibrary.checkEmpty());
    }

    @Test
    void testGet() {
        assertEquals(new ArrayList<>(), testLibrary.getDatabase());
    }

    @Test
    void testClear() {
        testLibrary.addCharacter("null");
        testLibrary.clear();
        assertTrue(testLibrary.checkEmpty());
    }

    @Test 
    void testAddChar() {
        testLibrary.addCharacter("dude");
        List<Character> library = testLibrary.getCharacters();
        Character character = library.get(0);
        assertFalse(testLibrary.checkEmpty());
        assertEquals("dude", character.getName());

    }

    @Test 
    void testAddCharWithDetails() {
        testLibrary.addCharWithData("null", "null", "null", "null", "null", "null", "null", "null");
        assertFalse(testLibrary.checkEmpty());
        List<Character> library = testLibrary.getCharacters();
        Character character = library.get(0);
        assertEquals("null", character.getName());
        assertEquals("null", character.getAge());
        assertEquals("null", character.getBackstory());
        assertEquals("null", character.getTimeline());
        assertEquals("null", character.getNotes());
    }

    @Test 
    void testRemoveChar() {
        testLibrary.addCharacter("bye");
        testLibrary.addCharacter("bye2");
        testLibrary.removeCharacter("bye");
        testLibrary.removeCharacter("len");
        testLibrary.removeCharacter("bye2");
        assertEquals(true, testLibrary.checkEmpty());

    }

    @Test 
    void testCheckEmpty() {
        assertEquals(true, testLibrary.checkEmpty());
    }

}
