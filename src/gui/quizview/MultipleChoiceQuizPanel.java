package gui.quizview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Manipulates the View to simulate the flow of a multiple choice quiz. Takes in data from the RunQuizPanel in order to update
 * the quiz state.
 */
public class MultipleChoiceQuizPanel extends JPanel {

    private JLabel questionLabel;
    private JPanel buttonPanel;
    private JButton[] answerButtons;

    public MultipleChoiceQuizPanel(){
        setLayout(new BorderLayout(10,50));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("Arial", Font.PLAIN ,40));
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(questionLabel, BorderLayout.NORTH);

        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2,2,10,10));

        answerButtons = new JButton[4];
        for(int i = 0; i < 4; i++){
            answerButtons[i] = new JButton("Choice: " + (i + 1));
            buttonPanel.add(answerButtons[i]);
        }

        add(buttonPanel,BorderLayout.CENTER);
    }

    public void addAnswerButtonListeners(ActionListener l){
        for(JButton button : answerButtons){
            //removes the old action listeners if there was a previous quiz
            for(ActionListener oldListener : button.getActionListeners()){
                button.removeActionListener(oldListener);
            }

            button.addActionListener(l);
        }
    }

    public void updateQuestion(ArrayList<String> answers, String question){
        for(int i = 0; i < 4; i++){
            answerButtons[i].setText(answers.get(i));
        }
        questionLabel.setText(question);
    }

    /**
     * Creates a delay after a question is answered to provide feedback to the user.
     * @param userAnswer the answer choice that was provided by the user
     * @param correctAnswer the correct answer choice based on the current card
     * @param onComplete a callback function that is invoked by .run()
     */
    public void revealQuestionResult(String userAnswer, String correctAnswer, Runnable onComplete){

        boolean isCorrect = userAnswer.equals(correctAnswer);

        for(JButton button : answerButtons){
            if(button.getText().equals(userAnswer)){
                if(isCorrect){
                    button.setBorder(BorderFactory.createLineBorder(Color.GREEN, 5));
                }
                else{
                    button.setBorder(BorderFactory.createLineBorder(Color.RED, 5));
                }
            }
        }

        for(JButton button : answerButtons){
            button.setEnabled(false);
        }

        Timer delay = new Timer(2000, e -> {
            for(JButton button : answerButtons){
                button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 5));
                button.setEnabled(true);
            }
            //the rest of the button action listener can run here.
            onComplete.run();
        });
        delay.setRepeats(false);
        delay.start();
    }

}
