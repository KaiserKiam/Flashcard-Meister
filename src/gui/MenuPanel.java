package gui;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    private JLabel titleLabel;
    private JLabel currentDeckLabel;
    private JButton quizButton;
    private JButton createCardsButton;
    private JButton loadCardsButton;
    private JButton editCardsButton;
    private JButton exitButton;

    /**
     * The view that holds the center of all application navigation.
     */
    public MenuPanel(){

        setLayout(new GridLayout(7, 1));

        titleLabel = new JLabel("Flashcard Meister");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //Marks the current deck loaded
        currentDeckLabel = new JLabel("Current Deck: None");
        currentDeckLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //create menu buttons
        quizButton = new JButton("Take a Quiz");
        createCardsButton = new JButton("Create");
        loadCardsButton = new JButton("Load");
        editCardsButton = new JButton("Edit");
        exitButton = new JButton("Exit");

        add(titleLabel);
        add(quizButton);
        add(createCardsButton);
        add(loadCardsButton);
        add(editCardsButton);
        add(exitButton);
        add(currentDeckLabel);
    }

    public JLabel getTitleLabel() {
        return titleLabel;
    }

    public JButton getQuizButton() {
        return quizButton;
    }

    public JLabel getCurrentDeckLabel() {
        return currentDeckLabel;
    }

    public JButton getCreateCardsButton() {
        return createCardsButton;
    }

    public JButton getLoadCardsButton() {
        return loadCardsButton;
    }

    public JButton getEditCardsButton() {
        return editCardsButton;
    }

    public JButton getExitButton() {
        return exitButton;
    }
}
