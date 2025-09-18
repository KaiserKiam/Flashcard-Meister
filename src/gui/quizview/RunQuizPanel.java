package gui.quizview;

import logic.ApplicationManager;
import logic.Quiz;
import logic.MultipleChoiceQuiz;
import logic.FlashcardQuiz;
import javax.swing.*;
import java.awt.*;

/**
 * Controls the flow of the quiz view and interacts with the application manager to align with proper quiz flow and card
 * presentation.
 */
public class RunQuizPanel extends JPanel {
    private ApplicationManager appManager;
    private CardLayout cardLayout;
    private JPanel quizViewPanel;
    private JPanel startPanel;
    private JLabel startLabel;
    private JButton startButton;
    private FlashcardQuizPanel flashcardQuizPanel;
    private MultipleChoiceQuizPanel mcQuizPanel;
    private QuizStatsPanel quizStatsPanel;
    private EndOfQuizPanel endOfQuizPanel;
    private JLabel deckName;
    private JButton quitButton;


    public RunQuizPanel(ApplicationManager appManager){
        this.appManager = appManager;

        setLayout(new BorderLayout(10,10));

        cardLayout = new CardLayout();

        deckName = new JLabel("Placeholder");
        add(deckName,BorderLayout.NORTH);

        startPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        startLabel = new JLabel("Press Start to Begin");
        startLabel.setFont(new Font("Arial",Font.BOLD,24));
        startLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10); // Adds 10px of padding
        startPanel.add(startLabel, gbc);

        startButton = new JButton("Start");
        startButton.setFont(new Font("Arial",Font.PLAIN,18));
        startButton.setPreferredSize(new Dimension(150, 50));
        gbc.gridy = 1;
        startPanel.add(startButton, gbc);

        quizViewPanel = new JPanel();
        quizViewPanel.setLayout(cardLayout);
        quizViewPanel.add(startPanel,"start");
        quizViewPanel.add(flashcardQuizPanel = new FlashcardQuizPanel(), "flashcard");
        quizViewPanel.add(mcQuizPanel = new MultipleChoiceQuizPanel(), "multipleChoice");
        quizViewPanel.add(quizStatsPanel =  new QuizStatsPanel(), "stats");
        quizViewPanel.add(endOfQuizPanel = new EndOfQuizPanel(), "end");
        add(quizViewPanel,BorderLayout.CENTER);

        quitButton = new JButton("quit");
        add(quitButton, BorderLayout.SOUTH);

        addTransitionPanelActionListeners();
    }

    /**
     * Initiates the beginning of a quiz
     */
    public void startQuiz(){
        Quiz currentQuiz = appManager.getQuiz();

        if(currentQuiz instanceof FlashcardQuiz){
            flashcardQuizPanel.updateCardText(appManager.getCurrentSideText());
            cardLayout.show(quizViewPanel, "flashcard");
        }
        else if(currentQuiz instanceof MultipleChoiceQuiz){
            mcQuizPanel.updateQuestion(appManager.getAnswerOptions(), appManager.getCurrentCard().getQuestion());
            cardLayout.show(quizViewPanel, "multipleChoice");
        }

        updateQuizView();
    }

    /**
     * establishes the button listeners for the quiz type selected
     */
    public void setupQuizListeners(){
        Quiz currentQuiz = appManager.getQuiz();
        if(currentQuiz instanceof MultipleChoiceQuiz){
            mcQuizPanel.addAnswerButtonListeners(e -> {
                JButton selectedButton = (JButton) e.getSource();
                String selectedAnswer = selectedButton.getText();
                String correctAnswer = appManager.getAnswer();

                mcQuizPanel.revealQuestionResult(selectedAnswer, correctAnswer,() -> {
                    appManager.submitAnswer(selectedAnswer);
                    updateQuizView();
                    System.out.println(appManager.getQuiz().getQuizStats());
                });
            });
        }
        else if(currentQuiz instanceof FlashcardQuiz){
            flashcardQuizPanel.addAnswerButtonListeners(e -> {
                JButton selectedButton = (JButton) e.getSource();
                String buttonChoice = ""; //string only needs to change if the correct button is pressed
                if(selectedButton == flashcardQuizPanel.getCorrectButton()){
                    buttonChoice = appManager.getAnswer();
                }
                appManager.submitAnswer(buttonChoice);
                updateQuizView();
            });

            flashcardQuizPanel.addFlipButtonListener(e -> {
                appManager.flipCard();
                flashcardQuizPanel.updateCardText(appManager.getCurrentSideText());
            });
        }
    }
    //done after the answer is submitted

    /**
     * Controls the flow of what happens after each question
     */
    private void updateQuizView(){
        Quiz currentQuiz = appManager.getQuiz();
        if(appManager.checkQuizOver()){
            cardLayout.show(quizViewPanel,"end");
        }
        else if(appManager.checkPhaseChange()){
            quizStatsPanel.updateStats(appManager.getStats(), appManager.getQuizSize());
            cardLayout.show(quizViewPanel,"stats");

            if (currentQuiz instanceof MultipleChoiceQuiz) {
                mcQuizPanel.updateQuestion(appManager.getAnswerOptions(), appManager.getCurrentCard().getQuestion());
            }
            else if(currentQuiz instanceof FlashcardQuiz){
                flashcardQuizPanel.updateCardText(appManager.getCurrentSideText());
            }
            appManager.resetPhaseCheck();
        }
        else {
            if (currentQuiz instanceof MultipleChoiceQuiz) {
                mcQuizPanel.updateQuestion(appManager.getAnswerOptions(), appManager.getCurrentCard().getQuestion());
            }
            else if(currentQuiz instanceof FlashcardQuiz) {
                flashcardQuizPanel.updateCardText(appManager.getCurrentSideText());
            }
        }
    }

    public JButton getQuitButton(){
        return quitButton;
    }

    public void showStartPanel(){
        deckName.setText("Deck: " + appManager.getDeckName());
        cardLayout.show(quizViewPanel,"start");
    }

    public JButton getStartButton(){
        return startButton;
    }

    private void addTransitionPanelActionListeners(){
        quizStatsPanel.getContinueButton().addActionListener(e -> {
            Quiz currentQuiz = appManager.getQuiz();

            if(currentQuiz instanceof FlashcardQuiz){
                cardLayout.show(quizViewPanel, "flashcard");
            }
            else if(currentQuiz instanceof MultipleChoiceQuiz){
                cardLayout.show(quizViewPanel, "multipleChoice");
            }
        });
    }

    public JButton getRestartButton(){
        return endOfQuizPanel.getRestartButton();
    }

    public JButton getChangeQuizButton(){
        return endOfQuizPanel.getChangeQuizButton();
    }
}
