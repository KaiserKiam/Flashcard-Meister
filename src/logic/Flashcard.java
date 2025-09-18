package logic;

/**
 * DataType to hold a flashcard's question and answer
 */
public class Flashcard {
    private String question;
    private String answer;

    public Flashcard(String q, String a){
        question = q;
        answer = a;
    }

    public String getQuestion(){
        return question;
    }

    public String getAnswer(){
        return answer;
    }

    public void setQuestion(String q){
        question = q;
    }

    public void setAnswer(String a){
        answer = a;
    }

    @Override
    public String toString(){
        return "Q: " + question + " A: " + answer;
    }
}
