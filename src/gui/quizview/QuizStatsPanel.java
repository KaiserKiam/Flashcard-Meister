package gui.quizview;

import javax.swing.*;
import java.awt.*;
import logic.QuizStats;

/**
 * Displays the stats after each phase has concluded
 */
public class QuizStatsPanel extends JPanel {
    private GridBagConstraints gbc;
    private JLabel summaryLabel;
    private JButton continueButton;
    private JLabel correctLabel;
    private JLabel correctCountLabel;
    private JLabel incorrectLabel;
    private JLabel incorrectCountLabel;
    private JLabel percentageLabel;

    public QuizStatsPanel(){
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        summaryLabel = new JLabel("Phase X Summary:");
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(summaryLabel,gbc);

        correctLabel = new JLabel("Correct:");
        correctLabel.setFont(new Font("Arial", Font.BOLD, 30));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(correctLabel, gbc);

        correctCountLabel = new JLabel("0");
        correctCountLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(correctCountLabel, gbc);

        incorrectLabel = new JLabel("Incorrect:");
        incorrectLabel.setFont(new Font("Arial", Font.BOLD, 30));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(incorrectLabel, gbc);

        incorrectCountLabel = new JLabel("0");
        incorrectCountLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(incorrectCountLabel, gbc);

        percentageLabel = new JLabel("You are X% of the way there!");
        percentageLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(percentageLabel,gbc);

        continueButton = new JButton("Continue");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(continueButton,gbc);
    }

    public JButton getContinueButton(){
        return continueButton;
    }

    /**
     * shows the user their progress so far
     * @param stats the stats of the quiz so far
     * @param totalQuestions the total amount of unique questions the quiz will ask
     */
    public void updateStats(QuizStats stats, int totalQuestions){
        int percent = (int)((stats.getCorrect() / (double)totalQuestions) * 100);
        summaryLabel.setText("Phase " + (stats.getPhase() - 1) + " Summary:");
        correctCountLabel.setText("" + stats.getCorrect());
        incorrectCountLabel.setText("" + stats.getIncorrect());
        percentageLabel.setText("You are " + percent + "% of the way there!");
    }
}
