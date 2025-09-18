package logic;

/**
 * Works in conjunction with a quiz to monitor the stats and give nphsae
 */
public class QuizStats {
    private int correct;
    private int incorrect;
    private int phase;

    public QuizStats(){
        correct = 0;
        incorrect = 0;
        phase = 1;
    }

    public int getCorrect() {
        return correct;
    }

    public int getIncorrect() {
        return incorrect;
    }

    public int getPhase() {
        return phase;
    }

    public void incrementCorrect(){
        correct++;
    }

    public void incrementIncorrect(){
        incorrect++;
    }

    public void incrementPhase(){
        phase++;
    }

    @Override
    public String toString(){
        return "Quiz Stats: √(" + correct + ") X(" + incorrect + ") phase: " + phase;
    }

}
