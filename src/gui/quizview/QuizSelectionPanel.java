package gui.quizview;

import javax.swing.*;
import java.awt.*;

/**
 * The View for quiz type selection
 */
public class QuizSelectionPanel extends JPanel {
    JButton mcQuizButton;
    JButton flashcardQuizButton;
    JButton backButton;


    public QuizSelectionPanel(){
        setLayout(new GridLayout(3,1));
        mcQuizButton = new JButton("MultipleChoice");
        flashcardQuizButton = new JButton("Flashcards");
        backButton = new JButton("Back");

        add(mcQuizButton);
        add(flashcardQuizButton);
        add(backButton);
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getMcQuizButton() {
        return mcQuizButton;
    }

    public JButton getFlashcardQuizButton() {
        return flashcardQuizButton;
    }
}
