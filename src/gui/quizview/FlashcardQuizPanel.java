package gui.quizview;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Manipulates the View to simulate the flow of a flashcard quiz. Takes in data from the RunQuizPanel in order to update
 * the quiz state.
 */
public class FlashcardQuizPanel extends JPanel {
    JPanel cardPanel;
    JPanel buttonPanel;
    JLabel flashcardLabel;
    JButton flipButton;
    JButton correctButton;
    JButton incorrectButton;

    public FlashcardQuizPanel(){
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel sizingPanel = new JPanel();
        sizingPanel.setLayout(new GridLayout(1,1));
        cardPanel = new JPanel();
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(40, 40, 40, 40),
                BorderFactory.createEtchedBorder()));
        cardPanel.setPreferredSize(new Dimension(50,150));
        sizingPanel.add(cardPanel);

        flashcardLabel = new JLabel("PlaceHolder");
        flashcardLabel.setFont(new Font("Arial",Font.BOLD,24));
        flashcardLabel.setHorizontalAlignment(SwingConstants.CENTER);
        flashcardLabel.setVerticalAlignment(SwingConstants.CENTER);
        cardPanel.add(flashcardLabel,BorderLayout.CENTER);
        add(sizingPanel,BorderLayout.CENTER);

        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1,3));
        flipButton = new JButton("flip");
        flipButton.setPreferredSize(new Dimension(150, 50));
        correctButton = new JButton("√");
        correctButton.setPreferredSize(new Dimension(150, 50));
        incorrectButton = new JButton("X");
        incorrectButton.setPreferredSize(new Dimension(150, 50));

        buttonPanel.add(flipButton);
        buttonPanel.add(correctButton);
        buttonPanel.add(incorrectButton);

        add(buttonPanel,BorderLayout.SOUTH);
    }

    public JButton getCorrectButton() {
        return correctButton;
    }

    public void addAnswerButtonListeners(ActionListener l) {
        JButton[] answerButtons = {correctButton, incorrectButton};
        for(JButton button : answerButtons){
            //removed the old action listener from the button currently in focus (can only call for all listeners)
            //prevents duplication of action listeners so program functions as intended
            for(ActionListener oldListener : button.getActionListeners()){
                button.removeActionListener(oldListener);
            }
            button.addActionListener(l);
        }
    }

    public void addFlipButtonListener(ActionListener l) {
        for (ActionListener oldListener : flipButton.getActionListeners()) {
            //removes old action listeners if the quiz has been restarted
            flipButton.removeActionListener(oldListener);
        }
        flipButton.addActionListener(l);
    }

    public void updateCardText(String currentText) {
        flashcardLabel.setText(currentText);
    }
}
