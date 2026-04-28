package model;

import static org.junit.Assert.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CharacterTest {
    private Character testCharacter;
    
    @BeforeEach
    void runBefore() {
        testCharacter = new Character("someGuy");
    }

    @Test
    void testConstructor() {
        assertEquals("someGuy", testCharacter.getName());
        assertEquals("", testCharacter.getAge());
        assertEquals("", testCharacter.getHeight());
        assertEquals("", testCharacter.getPronouns());
        assertEquals("", testCharacter.getBackstory());
        assertEquals("", testCharacter.getTimeline());
        assertEquals("", testCharacter.getAbilities());
        assertEquals("", testCharacter.getNotes());
    }

    @Test
    void testEditNameAgeHeightPrns() {
        testCharacter.editName("Felix");
        testCharacter.editAge("19");
        testCharacter.editHeight("5'4");
        testCharacter.editPronouns("he/him/his");
        assertEquals("Felix", testCharacter.getName());
        assertEquals("19", testCharacter.getAge());
        assertEquals("5'4", testCharacter.getHeight());
        assertEquals("he/him/his", testCharacter.getPronouns());
    }

    @Test
    void testEditBackstoryTlAbilitiesNotes() {
        testCharacter.editBackstory("born in BC");
        testCharacter.editTimeline("studying at UBC");
        testCharacter.editAbilites("coding");
        testCharacter.editNotes(":]");
        assertEquals("born in BC", testCharacter.getBackstory());
        assertEquals("studying at UBC", testCharacter.getTimeline());
        assertEquals("coding", testCharacter.getAbilities());
        assertEquals(":]", testCharacter.getNotes());
    }

    @Test
    void testMultipleEdits() {
        testCharacter.editAge("34");
        testCharacter.editAge("999");
        assertEquals("999", testCharacter.getAge());
    }

    @Test
    void testCharacterDetails() {
        testCharacter.editName("Adam");
        testCharacter.editAge("25");
        testCharacter.editHeight("6'3");
        testCharacter.editPronouns("he/they");
        testCharacter.editBackstory("born in Japan");
        testCharacter.editTimeline("studying at MIT");
        testCharacter.editAbilites("Ice Skating");

        assertEquals(("NAME: Adam"  
                    + "\nAGE: 25" 
                    + "\nPRONOUNS: he/they" 
                    + "\nHEIGHT: 6'3" 
                    + "\nBACKSTORY: born in Japan" 
                    + "\nTIMELINE: studying at MIT" 
                    + "\nABILITIES: Ice Skating"  
                    + "\nNOTES: "), 
                    testCharacter.characterDetails("Adam"));
    }

    @Test
    void testPrns() {
        testCharacter.editPronouns("she");
        assertEquals("she/her/hers", testCharacter.getPronouns());

        testCharacter.editPronouns("he");
        assertEquals("he/him/his", testCharacter.getPronouns());

        testCharacter.editPronouns("they");
        assertEquals("they/them/theirs", testCharacter.getPronouns());

    }

}
