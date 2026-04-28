package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// library of all characters 
public class Library implements Writable {
    private String name;
    private List<Character> library;

    // EFFECTS: creates empty library with name 
    public Library(String name) {
        this.name = name;
        library = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public List<Character> getDatabase() {
        return this.library;
    }

    // EFFECTS: clears library
    public void clear() {
        library = new ArrayList<>();
    }

    // EFFECTS: returns immutable list of characters in library 
    public List<Character> getCharacters() {
        return Collections.unmodifiableList(library);
    }
    
    // EFFECTS: returns amount of characters in library 
    public int numCharacters() {
        return library.size();
    }

    // EFFECTS: checks if library is empty 
    public boolean checkEmpty() {
        return library.isEmpty();
    }

    // REQUIRES: character name 
    // MODIFIES: this 
    // EFFECTS: adds character to library 
    public void addCharacter(String name) {
        library.add(new Character(name));
        EventLog.getInstance().logEvent(new Event("Added character: " + name));
    }

    // REQUIRES: all attributes of character
    // MODIFIES: this
    // EFFECTS: loads preexisting character with all attributes
    public void addCharWithData(String name, String age, 
                                String height, String pronouns, 
                                String backstory, String timeline, 
                                String abilites, String notes) {
        Character character = new Character(name);
        character.editAge(age);
        character.editHeight(height);
        character.editPronouns(pronouns);
        character.editBackstory(backstory);
        character.editTimeline(timeline);
        character.editAbilites(abilites);
        character.editNotes(notes);
        library.add(character);
    }

    // REQUIRES: character name 
    // MODIFIES: this 
    // EFFECTS: removes character from library 
    public void removeCharacter(String name) {
        for (Character c : library) {
            if (c.getName().equals(name)) {
                Character named = c;
                library.remove(named);
                break;
            }
        }
        EventLog.getInstance().logEvent(new Event("Removed character: " + name));
    }

    @Override
    // EFFECTS: records as json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("characters", libraryToJson());
        return json;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray libraryToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Character c: library) {
            jsonArray.put(c.toJson());
        }

        return jsonArray;
    }

}
