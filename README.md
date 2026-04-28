# Character Database

### What does it do? 
This application acts as a personal wikipedia for storing character information. You are able to enter details such as 
- physical traits  
- abilites 
- backstory/timeline

in order to keep track of each character for whatever use you desire and access each entry easily from a homepage. 

### Why is this important? 
Many online "wiki"-like websites such as Fandom are either riddled with ads or not made for the specific purpose of storing character information. I intend to make a simple interface with predetermined fields so that whether you're scripting NPCs for a Dungeons and Dragons session or collecting a store of your favourite anime characters you'll find them less of a hassle to keep track of. 

---

### User Stories 
1. I want to add a new character to my database along with their name, age and height [X]

2. I want to see all my characters from a home page and select the one I want to view [X]

3. I want to edit an existing character's backstory [X]

4. I want to remove a character from my database [X]

5. I want to be able to save my character library if I want [X]

6. I want to be able to have the option to load my character library [X]

### Phase 4: Task 3
If I had more time to improve on my project, I would change my button to an interface instead of having it be a class. I already refactored my code to extend a newly added Button class to avoid repetition, but I now think it would be more fitting to have it be an interface instead because then I would be able to add specific button behaviour without having to specify it beforehand. I'm not exactly sure how I would do this, but I would also refactor the communication between homepage and charpage and their respective buttons in a less convoluted way, since the way I did it was probably borne of inexperience and I would rather have the information all stem from homepage and have charpage and button draw from that directly as opposed to button talking to charpage then charpage talking to button which talks to homepage etc. 