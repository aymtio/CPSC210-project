package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Character;
import model.Library;

class JsonWriterTest extends JsonTest {
    
    @Test
    void testWriterInvalidFile() {
        try {
            Library dtb = new Library("My library");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyLibrary() {
        try {
            Library dtb = new Library("My library");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyLibrary.json");
            writer.open();
            writer.write(dtb);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyLibrary.json");
            dtb = reader.read();
            assertEquals("My library", dtb.getName());
            assertEquals(0, dtb.numCharacters());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralLibrary() {
        try {
            Library dtb = new Library("My library");
            dtb.addCharacter("Sara");
            dtb.addCharacter("Joe");
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralLibrary.json");
            writer.open();
            writer.write(dtb);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralLibrary.json");
            dtb = reader.read();
            assertEquals("My library", dtb.getName());
            List<Character> characters = dtb.getCharacters();
            assertEquals(2, characters.size());
            checkThingy("Sara", characters.get(0));
            checkThingy("Joe", characters.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
