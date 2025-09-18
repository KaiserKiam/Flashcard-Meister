package logic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * A Quiz type that turns the flashcards into multiple choice questions
 */
public class MultipleChoiceQuiz extends Quiz{
    private ArrayList<String> answerOptions;
    private ArrayList<Flashcard> answerPool;

    public MultipleChoiceQuiz(Deck d){
        super(d);
        answerOptions = new ArrayList<>();
        answerPool = new ArrayList<>(d.getCards());
        generateMultipleChoiceOptions();
    }

    @Override
    public void updateQuiz(String answer){
        super.updateQuiz(answer);
        generateMultipleChoiceOptions();
    }

    @Override
    protected void transitionPhase(){
        super.transitionPhase();
        generateMultipleChoiceOptions();
    }

    private void generateMultipleChoiceOptions(){
        //useful for after the first call to the method because it removes the previous answer options
        answerOptions.clear();
        //used in the answer options so the quiz flow is not interrupted
        ArrayList<Flashcard> incorrectOptions = new ArrayList<>(answerPool);

        answerOptions.add(getCurrentCard().getAnswer());
        incorrectOptions.remove(getCurrentCard());

        Random random = new Random();
        int randomIndex = 0;
        Flashcard randomCard;

        for(int i = 0; i < 3; i++){
            randomIndex = random.nextInt(incorrectOptions.size());
            randomCard = incorrectOptions.get(randomIndex);
            answerOptions.add(randomCard.getAnswer());
            incorrectOptions.remove(randomIndex);
        }

        Collections.shuffle(answerOptions);
    }

    public ArrayList<String> getAnswerOptions(){
        return answerOptions;
    }
}
