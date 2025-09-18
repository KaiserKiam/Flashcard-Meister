package logic;

import java.util.ArrayList;

/**
 * Acts as a bridge between the GUI and the Deck/Quiz state through handling the Deck loading and Quiz flow.
 */
public class ApplicationManager {

    public static final String FOLDER = "decks/";
    public static final int FCQUIZ = 0;
    public static final int MCQUIZ = 1;
    private String deckName;
    private Deck deck;
    private Quiz quiz;
    private int lastQuizType;

    public ApplicationManager(){
        deck = new Deck();
        quiz = null;
    }

    public String getDeckName(){
        return deckName;
    }

    public Quiz getQuiz(){
        return quiz;
    }

    public int getQuizSize(){
        return deck.getCards().size();
    }

    public Flashcard getCurrentCard(){
        return quiz.getCurrentCard();
    }

    public ArrayList<Flashcard> getCards(){
        return deck.getCards();
    }

    public QuizStats getStats(){
        return quiz.getQuizStats();
    }

    public int getLastQuizType(){
        return lastQuizType;
    }

    public boolean checkQuizOver(){
        return quiz.isQuizOver();
    }

    public boolean checkPhaseChange(){
        return quiz.isPhaseComplete();
    }

    public ArrayList<String> getAnswerOptions(){
        if(quiz instanceof MultipleChoiceQuiz){
            return ((MultipleChoiceQuiz) quiz).getAnswerOptions();
        }
        else {
            throw new IllegalStateException("Attempted to get multiple choice options from a non-multiple choice quiz.");
        }
    }

    public void loadDeck(String fileName){
        deck = DeckIOHandler.loadDeck(FOLDER + fileName);
        deckName = fileName;
    }


    public void populateDeckPreview(ArrayList<Flashcard> cards){
        deck.getCards().clear();
        deck.getCards().addAll(cards);
    }

    public void saveDeck(String fileName){
        DeckIOHandler.saveDeck(deck, fileName);
        deckName = fileName;
    }

    public void clearDeck(){
        deck = new Deck();
        deckName = "None";
    }

    public void chooseQuiz(int choice){
        lastQuizType = choice;
        switch(choice){
            case FCQUIZ:
                quiz = new FlashcardQuiz(deck);
                break;
            case MCQUIZ:
                quiz = new MultipleChoiceQuiz(deck);
                break;
        }
    }

    public void resetQuiz(){
        quiz = null;
    }

    public String getAnswer(){
        return getCurrentCard().getAnswer();
    }

    public void submitAnswer(String answer){
        quiz.updateQuiz(answer);
    }

    public void resetPhaseCheck(){
        quiz.resetPhaseComplete();
    }

    public String getCurrentSideText(){
        if (quiz instanceof FlashcardQuiz){
            return((FlashcardQuiz)quiz).getCurrentSide();
        }
        return "Error: Not a Flashcard Quiz";
    }

    public void flipCard(){
        if (quiz instanceof FlashcardQuiz){
            ((FlashcardQuiz)quiz).flipCard();
        }
    }
}
