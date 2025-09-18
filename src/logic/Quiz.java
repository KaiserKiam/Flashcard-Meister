package logic;

import java.util.ArrayList;

/**
 * The base Quiz class that controls the flow of a quiz session
 */
public abstract class Quiz {
    private ArrayList<Flashcard> questionSet;
    private ArrayList<Flashcard> remainingCards;
    private Deck deck;
    private QuizStats stats;
    private int currentIndex;
    private Flashcard currentCard;
    private boolean isQuizOver;
    private boolean isPhaseComplete;

    public Quiz(Deck d){
        deck = d;
        questionSet = new ArrayList<>(d.getCards());
        currentIndex = 0;
        remainingCards = new ArrayList<>();
        currentCard = questionSet.getFirst();
        stats = new QuizStats();
        isQuizOver = false;
        isPhaseComplete = false;
    }

    public Flashcard getCurrentCard(){
        return currentCard;
    }

    public QuizStats getQuizStats(){
        return stats;
    }

    public boolean isQuizOver(){
        return isQuizOver;
    }

    public boolean isPhaseComplete(){
        return isPhaseComplete;
    }

    public void resetPhaseComplete(){
        isPhaseComplete = false;
    }

    public void updateQuiz(String answer){
        processAnswer(answer);
        if(currentIndex < questionSet.size() - 1){
            currentIndex++;
            currentCard = questionSet.get(currentIndex);
        }
        else{
            transitionPhase();
        }
    }

    private void processAnswer(String answer){
        if(answer.equals(currentCard.getAnswer())){
            stats.incrementCorrect();
        }
        else{
            stats.incrementIncorrect();
            remainingCards.add(currentCard);
        }
    }

    protected void transitionPhase(){
        if(remainingCards.isEmpty()){
            isQuizOver = true;
        }
        else{
            stats.incrementPhase();
            isPhaseComplete = true;
            ArrayList<Flashcard> temp;
            temp = questionSet;
            questionSet = remainingCards;
            remainingCards = temp;
            remainingCards.clear();
            currentIndex = 0;
            currentCard = questionSet.getFirst();
        }
    }
}
