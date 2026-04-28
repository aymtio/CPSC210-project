package model;

import org.json.JSONObject;
import persistence.Writable;

// represents new character with descriptors 
public class Character implements Writable {
    private String name;       // character name 
    private String age;           // character age 
    private String backstory;  // character backstory
    private String timeline;   // character timeline 
    private String pronouns;   // character pronouns 
    private String height;     // character height 
    private String abilites;   // character abilities 
    private String notes;      // miscellaneous field for other attributes

    // REQUIRES: name of character 
    // EFFECTS: creates new character with blank fields for non specified attributes
    public Character(String charName) {
        name = charName;
        age = "";
        height = "";
        backstory = "";
        timeline = "";
        pronouns = "";
        abilites = "";
        notes = "";

    } 


    public String getName() {
        return this.name;
    }

    public String getAge() {
        return this.age;
    }

    public String getBackstory() {
        return this.backstory;
    }

    public String getTimeline() {
        return this.timeline;
    }

    public String getPronouns() {
        return this.pronouns;
    }

    public String getAbilities() {
        return this.abilites;
    }

    public String getHeight() {
        return this.height;
    }

    public String getNotes() {
        return this.notes;
    }

    // REQUIRES: string new name 
    // MODIFIES: this
    // EFFECTS: name is changed to new entry 
    public void editName(String newName) {
        name = newName; 
        EventLog.getInstance().logEvent(new Event("Edited name to: " + name));
    }

    // REQUIRES: int new age 
    // MODIFIES: this
    // EFFECTS: age is changed to new entry 
    public void editAge(String newAge) {
        age = newAge;
        EventLog.getInstance().logEvent(new Event("Edited age to: " + name));
    }

    // REQUIRES: string new backstory 
    // MODIFIES: this
    // EFFECTS: backstory is changed to new entry 
    public void editBackstory(String newBackstory) {
        backstory = newBackstory;
        EventLog.getInstance().logEvent(new Event("Edited backstory to: " + name));
    }

    // REQUIRES: string new timeline 
    // MODIFIES: this
    // EFFECTS: timeline is changed to new entry 
    public void editTimeline(String newTimeline) {
        timeline = newTimeline;
        EventLog.getInstance().logEvent(new Event("Edited timeline to: " + name));
    }

    // REQUIRES: string new pronouns 
    // MODIFIES: this
    // EFFECTS: pronouns are changed to new entry 
    public void editPronouns(String newPronouns) {
        if (newPronouns.equals("he")) {
            pronouns = "he/him/his";
        } else if (newPronouns.equals("she")) {
            pronouns = "she/her/hers";
        } else if (newPronouns.equals("they")) {
            pronouns = "they/them/theirs";
        } else {
            pronouns = newPronouns;
        }
        EventLog.getInstance().logEvent(new Event("Edited pronouns to: " + name));
    }

    // REQUIRES: string new height 
    // MODIFIES: this
    // EFFECTS: height is changed to new entry 
    public void editHeight(String newHeight) {
        height = newHeight;
        EventLog.getInstance().logEvent(new Event("Edited height to: " + name));
    }

    // REQUIRES: string new abilities 
    // MODIFIES: this
    // EFFECTS: abilities are changed to new entry 
    public void editAbilites(String newAbilities) {
        abilites = newAbilities;
        EventLog.getInstance().logEvent(new Event("Edited abilities to: " + name));
    }

    // REQUIRES: string new abilities 
    // MODIFIES: this
    // EFFECTS: notes are changed to new entry 
    public void editNotes(String newNotes) {
        notes = newNotes;
        EventLog.getInstance().logEvent(new Event("Edited notes to: " + name));
    }

    // REQUIRES: name of character to list details
    // EFFECTS: returns 
    public String characterDetails(String name) {
        return ("NAME: " + this.name 
                + "\nAGE: " + this.age 
                + "\nPRONOUNS: " + this.pronouns 
                + "\nHEIGHT: " + this.height 
                + "\nBACKSTORY: " + this.backstory 
                + "\nTIMELINE: " + this.timeline 
                + "\nABILITIES: " + this.abilites 
                + "\nNOTES: " + this.notes);
    }

    @Override
    // EFFECTS: records as json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("character", name);
        json.put("age", age);
        json.put("height", height);
        json.put("pronouns", pronouns);
        json.put("backstory", backstory);
        json.put("timeline", timeline);
        json.put("abilities", abilites);
        json.put("notes", notes);
        return json;
    }

}
