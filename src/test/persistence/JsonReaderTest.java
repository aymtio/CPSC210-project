package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import model.Library;
import model.Character;

class JsonReaderTest extends JsonTest {
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Library dtb = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyLibrary() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyLibrary.json");

        try {
            Library dtb = reader.read();
            assertEquals("My library", dtb.getName());
            assertEquals(0, dtb.numCharacters());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralLibrary() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralLibrary.json");
        try {
            Library dtb = reader.read();
            List<Character> characters = dtb.getCharacters();
            assertEquals("My library", dtb.getName());
            assertEquals(2, characters.size());
            checkThingy("Sara", characters.get(0));
            checkThingy("Joe", characters.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
