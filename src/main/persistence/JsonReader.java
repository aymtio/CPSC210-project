// code based off JsonSerializationDemo

package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Library;

// represents reader that reads database from json data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file 
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads database file and returns it, throws exception if error occurs
    public Library read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseLibrary(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it 
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses library from JSON object and returns it
    private Library parseLibrary(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Library dtb = new Library(name);
        addCharacters(dtb, jsonObject);
        return dtb;
    }

    // MODIFIES: dtb
    // EFFECTS: parses characters from JSON object and adds them to library
    private void addCharacters(Library dtb, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("characters");
        for (Object json : jsonArray) {
            JSONObject nextCharacter = (JSONObject) json;
            addCharacter(dtb, nextCharacter);
        }
    }

    // MODIFIES: dtb
    // EFFECTS: parses character from JSON object and adds it to library
    private void addCharacter(Library dtb, JSONObject jsonObject) {
        String name = jsonObject.getString("character");
        String age = jsonObject.getString("age");
        String height = jsonObject.getString("height");
        String pronouns = jsonObject.getString("pronouns");
        String backstory = jsonObject.getString("backstory");
        String timeline = jsonObject.getString("timeline");
        String abilities = jsonObject.getString("abilities");
        String notes = jsonObject.getString("notes");
        
        dtb.addCharWithData(name, age, height, pronouns, backstory, timeline, abilities, notes);

    }

}
