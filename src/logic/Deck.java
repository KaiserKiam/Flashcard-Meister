package logic;

import java.util.ArrayList;

/**
 * Holds a stack of flashcards
 */
public class Deck {
    ArrayList<Flashcard> flashcards;

    public Deck(){
        flashcards = new ArrayList<>();
    }

    public void addFlashcard(Flashcard flashcard){
        flashcards.add(flashcard);
    }

    public ArrayList<Flashcard> getCards(){
        return flashcards;
    }

}
