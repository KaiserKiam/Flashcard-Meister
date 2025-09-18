package gui;

import gui.quizview.QuizSelectionPanel;
import gui.quizview.RunQuizPanel;
import logic.ApplicationManager;
import logic.Flashcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Houses all GUI components and is the central hub for all action listeners that deal with navigation
 * and deck/quiz traversal
 */
public class MainFrame extends JFrame {
    private ApplicationManager appManager;
    private JPanel mainPanel;
    private MenuPanel menuPanel;
    private QuizSelectionPanel quizSelectionPanel;
    private RunQuizPanel runQuizPanel;
    private ImportPanel importPanel;
    private CreatePanel createPanel;
    private EditPanel editPanel;
    private CardLayout cardLayout;

    //Title pulsing Effect
    private Timer pulseTimer;
    private int fontSize = 50;
    private boolean growing = true;

    public MainFrame(){
        appManager = new ApplicationManager();

        setBackground(Color.BLACK);
        setTitle("Flashcard Meister");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(menuPanel = new MenuPanel(),"menu");
        mainPanel.add(quizSelectionPanel = new QuizSelectionPanel(), "quiz");
        mainPanel.add(runQuizPanel = new RunQuizPanel(appManager),"runQuiz");
        mainPanel.add(importPanel = new ImportPanel(appManager),"load");
        mainPanel.add(createPanel = new CreatePanel(),"create");
        mainPanel.add(editPanel = new EditPanel(), "edit");

        addMenuPanelActionListeners();
        addImportPanelActionListeners();
        addCreatePanelActionListeners();
        addEditPanelActionListeners();
        addQuizSelectionPanelActionListeners();
        addRunQuizActionListeners();

        //pulsing effect for title
        pulseTimer = new Timer(45, e -> {
            if(growing){
                fontSize++;
                if(fontSize == 60){
                    growing = false;
                }
            }
            else{
                fontSize--;
                if(fontSize == 40){
                    growing = true;
                }
            }
            menuPanel.getTitleLabel().setFont(new Font("Serif", Font.BOLD, fontSize));
        });
        pulseTimer.start();

        add(mainPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //setExtendedState(Frame.MAXIMIZED_BOTH);
        setSize(620,480);
        setVisible(true);
    }

    /**
     * Saves the GUI list model to the desired deck
     * @param panel any panel that facilitates saving functionality
     */
    private void saveListToDeck(SavablePanel panel){
        String fileName = panel.getNameForFile();
        DefaultListModel<Flashcard> listModel = panel.getFlashcardModel();
        ArrayList<Flashcard> cardsToSave = new ArrayList<>();

        for(int i = 0; i < listModel.getSize(); i++){
            cardsToSave.add(listModel.getElementAt(i));
        }

        appManager.populateDeckPreview(cardsToSave);
        appManager.saveDeck(fileName);

        menuPanel.getCurrentDeckLabel().setText("Current Deck: " + appManager.getDeckName());
        cardLayout.show(mainPanel,"menu");
    }

    private void addMenuPanelActionListeners(){
        menuPanel.getQuizButton().addActionListener(e -> {
            cardLayout.show(mainPanel, "quiz");
        });

        menuPanel.getCreateCardsButton().addActionListener(e ->{
            String userInput = JOptionPane.showInputDialog(this, "Enter a name for the Flashcard Set: ");
            if(userInput == null){
                cardLayout.show(mainPanel,"menu");
            }
            else{
                createPanel.getDeckNameLabel().setText(userInput);
                cardLayout.show(mainPanel, "create");
            }
        });

        menuPanel.getExitButton().addActionListener(e -> {
            dispose();
        });

        menuPanel.getLoadCardsButton().addActionListener(e -> {
            importPanel.refreshDeckList();
            cardLayout.show(mainPanel, "load");
        });

        menuPanel.getEditCardsButton().addActionListener(e -> {
            if (!appManager.getCards().isEmpty()) {
                editPanel.getDeckNameLabel().setText(appManager.getDeckName());
                for (Flashcard card : appManager.getCards()) {
                    editPanel.getFlashcardModel().addElement(card);
                }
                cardLayout.show(mainPanel, "edit");
            }
            else{
                JOptionPane.showMessageDialog(this,"Must Create or Load a deck before editing");
            }
        });
    }

    private void addImportPanelActionListeners(){
        importPanel.getBackButton().addActionListener(e -> {
            appManager.clearDeck();
            cardLayout.show(mainPanel,"menu");
            menuPanel.getCurrentDeckLabel().setText("Current Deck: " + appManager.getDeckName());
        });

        importPanel.getChooseButton().addActionListener(e -> {
            menuPanel.getCurrentDeckLabel().setText("Current Deck: " + appManager.getDeckName());
            cardLayout.show(mainPanel,"menu");
        });
    }

    private void addCreatePanelActionListeners(){
        createPanel.getAddCardButton().addActionListener(e -> {
            String question = createPanel.getQuestionText();
            String answer = createPanel.getAnswerText();

            if(!question.isEmpty() && !answer.isEmpty()){
                createPanel.addCardToView(question,answer);
                createPanel.clearInput();
            }
            else{
                JOptionPane.showMessageDialog(this,"The Question or Answer must not be blank.");
            }
            createPanel.getSaveButton().setEnabled(true);
        });

        createPanel.getSaveButton().addActionListener(e ->{
            saveListToDeck(createPanel);
        });

        createPanel.getBackButton().addActionListener(e -> {
            JOptionPane.showConfirmDialog(this,"Are you sure you want to exit creation? All input will be lost.");
            cardLayout.show(mainPanel,"menu");
        });
    }

    private void addEditPanelActionListeners(){
        editPanel.getBackButton().addActionListener(e ->{
            editPanel.getFlashcardModel().clear();
            System.out.println(appManager.getDeckName());
            cardLayout.show(mainPanel,"menu");
        });

        editPanel.getSaveButton().addActionListener(e -> {
            saveListToDeck(editPanel);
            editPanel.getFlashcardModel().clear();
        });
    }

    private void addQuizSelectionPanelActionListeners(){
        ActionListener quizButtonListener = e -> {
            if(appManager.getCards().isEmpty()){
                JOptionPane.showMessageDialog(this,"Deck must be loaded before starting a Quiz");
                return;
            }

            JButton button = (JButton) e.getSource();

            if(button == quizSelectionPanel.getFlashcardQuizButton()){
                appManager.chooseQuiz(ApplicationManager.FCQUIZ);
            }
            else if(button == quizSelectionPanel.getMcQuizButton()){
                if(appManager.getCards().size() < 4){
                    JOptionPane.showMessageDialog(this,"Multiple Choice Quiz requires at least 4 cards.");
                    return;
                }
                appManager.chooseQuiz(ApplicationManager.MCQUIZ);
            }
            runQuizPanel.setupQuizListeners();
            cardLayout.show(mainPanel, "runQuiz");
            runQuizPanel.showStartPanel();
        };

        quizSelectionPanel.getFlashcardQuizButton().addActionListener(quizButtonListener);
        quizSelectionPanel.getMcQuizButton().addActionListener(quizButtonListener);
        quizSelectionPanel.getBackButton().addActionListener(e -> {
            cardLayout.show(mainPanel,"menu");
        });
    }

    private void addRunQuizActionListeners(){
        runQuizPanel.getQuitButton().addActionListener(e -> {
            System.out.println("quit button action listener created");
            int option = JOptionPane.showConfirmDialog(this,"Are you sure you want to quit?", "Confirm Quit", JOptionPane.YES_NO_OPTION);

            if(option == JOptionPane.YES_OPTION){
                appManager.resetQuiz();
                cardLayout.show(mainPanel,"menu");
            }
        });

        runQuizPanel.getStartButton().addActionListener(e -> {
            runQuizPanel.startQuiz();
        });

        runQuizPanel.getRestartButton().addActionListener(e -> {
            appManager.chooseQuiz(appManager.getLastQuizType());
            runQuizPanel.setupQuizListeners();
            runQuizPanel.showStartPanel();
        });

        runQuizPanel.getChangeQuizButton().addActionListener(e -> {
            appManager.resetQuiz();
            cardLayout.show(mainPanel,"quiz");
        });
    }
}
