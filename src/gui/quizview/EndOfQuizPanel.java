package gui.quizview;

import javax.swing.*;
import java.awt.*;

/**
 * Provides a view for the end of a quiz.
 */
public class EndOfQuizPanel extends JPanel {
    JLabel quizOverLabel;
    JButton restartButton;
    JButton changeQuizButton;

    public EndOfQuizPanel(){
        setLayout(new GridLayout(3,1));

        quizOverLabel = new JLabel("100% Quiz Over!");
        quizOverLabel.setFont(new Font("Arial", Font.BOLD, 30));
        quizOverLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(quizOverLabel);

        restartButton = new JButton("Restart");
        add(restartButton);

        changeQuizButton = new JButton("Change Quiz");
        add(changeQuizButton);

    }

    public JButton getRestartButton(){
        return restartButton;
    }

    public JButton getChangeQuizButton(){
        return changeQuizButton;
    }

}
