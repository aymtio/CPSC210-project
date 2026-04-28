package persistence;

import model.Character;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkThingy(String name, Character character) {
        assertEquals(name, character.getName());
    }
}
