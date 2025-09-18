package logic;

/**
 * Type of quiz that mimicks the traditional way to study flashcards
 */
public class FlashcardQuiz extends Quiz{
    private boolean isShowingQuestion;

    public FlashcardQuiz(Deck d){
        super(d);
        isShowingQuestion = true;
    }

    @Override
    public void updateQuiz(String answer){
        super.updateQuiz(answer);
        isShowingQuestion = true;
    }

    @Override
    protected void transitionPhase(){
        super.transitionPhase();
        isShowingQuestion = true;
    }

    public String getCurrentSide(){
        if(isShowingQuestion){
            return getCurrentCard().getQuestion();
        }
        else{
            return getCurrentCard().getAnswer();
        }
    }

    public void flipCard(){
        isShowingQuestion = !isShowingQuestion;
    }
}
