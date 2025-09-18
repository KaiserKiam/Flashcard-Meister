package gui;

import logic.Flashcard;
import javax.swing.*;
import java.awt.*;

/**
 * View for creating flashcard sets. Includes methods that prepare the view for data display.
 */
public class CreatePanel extends JPanel implements SavablePanel {
    private JPanel inputPanel;
    private JPanel buttonPanel;

    private JLabel deckNameLabel;
    private DefaultListModel<Flashcard> flashcardModel;
    private JList<Flashcard> flashcardJList;
    private JScrollPane flashcardListScrollPane;

    private JTextField questionTextField;
    private JTextField answerTextField;

    private JButton backButton;
    private JButton addCardButton;
    private JButton saveButton;




    public CreatePanel(){
        setLayout(new BorderLayout(10,10));


        deckNameLabel = new JLabel("PlaceHolder");
        add(deckNameLabel,BorderLayout.NORTH);

        //Card List
        flashcardModel = new DefaultListModel<>();
        flashcardJList = new JList<>(flashcardModel);
        flashcardJList.setCellRenderer(new FlashcardRenderer());
        flashcardListScrollPane = new JScrollPane(flashcardJList);
        add(flashcardListScrollPane,BorderLayout.CENTER);

        inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        questionTextField = new JTextField(20);
        questionTextField.setBorder(BorderFactory.createTitledBorder("Question:"));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        inputPanel.add(questionTextField,gbc);

        answerTextField = new JTextField(20);
        answerTextField.setBorder(BorderFactory.createTitledBorder("Answer:"));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        inputPanel.add(answerTextField,gbc);

        buttonPanel = new JPanel(new GridLayout(1,3));
        addCardButton = new JButton("Add Card");
        saveButton = new JButton("Save");
        saveButton.setEnabled(false);
        backButton = new JButton("Back");

        buttonPanel.add(addCardButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel,gbc);

        add(inputPanel,BorderLayout.SOUTH);

    }

    public JLabel getDeckNameLabel(){
        return deckNameLabel;
    }

    @Override
    public String getNameForFile(){
        return deckNameLabel.getText();
    }

    public String getQuestionText(){
        return questionTextField.getText();
    }

    public String getAnswerText(){
        return answerTextField.getText();
    }

    public void clearInput(){
        questionTextField.setText("");
        answerTextField.setText("");
    }

    @Override
    public DefaultListModel<Flashcard> getFlashcardModel(){
        return flashcardModel;
    }

    public JButton getAddCardButton(){
        return addCardButton;
    }

    public JButton getSaveButton(){
        return saveButton;
    }

    public JButton getBackButton(){
        return backButton;
    }

    public void addCardToView(String q, String a){
        flashcardModel.addElement(new Flashcard(q,a));
    }
}
