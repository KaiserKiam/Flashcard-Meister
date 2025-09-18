# Flashcard-Meister
This program is a flashcard studying tool that allows for flashcard deck creation and management as well as studying through quiz modes. I wanted to create Flashcard Meister so I could have a personalized study tool where I can experiment with certain quiz styles and see what works for me. This application helped me understand the fundamentals of object-oriented programming and how expandability and maintenance benefit from good practices.

*Features:*

* Deck Creation and Editing: Can easily create decks from scratch or edit existing ones.
* Deck Storage: Decks are saved as .txt files and placed into a local folder. 
* Deck Loading: Can view the list of decks located in the local folder. When selected, the decks reveal a preview of their contents
* Quiz Modes: 
  * Classic Flashcards: A quiz where you flip cards over and self-evaluate your knowledge.
  * Multiple Choice: 4 options to pick from and one correct answer, provides the user with feedback after a question is selected.
* Leitner System Phasing: I learned that the way I styled the quiz flow is known as the Leitner System. It's a phased approach that pools any questions the user gets wrong into the next phase until all questions are answered correctly.
* Phase Feedback: after each phase the user can see how many questions they answered correctly/incorrectly as well as their progress percentage.

*Possible ToDos:*

* Clean up the create and edit panels since I realize they have pretty similar functionality. Possibly make a new panel that incorporates the similar functionality
* Play around with color and look into how I could further change the design of the UI.
* revamp the file IO to allow users to import text files they might want to place into the specified folder instead of using the create panel.
* I would like to add more quiz types and possibly make different quiz flows that could also be extended into quiz types.
