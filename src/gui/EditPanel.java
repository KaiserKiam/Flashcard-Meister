package gui;

import logic.Flashcard;
import javax.swing.*;
import java.awt.*;

/**
 * Shows the view for flashcard editing. Includes methods that prep the view for data display
 */
public class EditPanel extends JPanel implements SavablePanel {
    private JPanel inputPanel;
    private JPanel buttonPanel;

    private JLabel deckNameLabel;
    private DefaultListModel<Flashcard> flashcardModel;
    private JList<Flashcard> flashcardJList;
    private JScrollPane flashcardListScrollPane;

    private JTextField questionTextField;
    private JTextField answerTextField;

    private JButton changeButton;
    private JButton saveButton;
    private JButton backButton;
    private JButton removeButton;

    public EditPanel(){
        setLayout(new BorderLayout(10,10));

        deckNameLabel = new JLabel("Placeholder");
        add(deckNameLabel,BorderLayout.NORTH);
        flashcardModel = new DefaultListModel<>();
        flashcardJList = new JList<>(flashcardModel);
        flashcardJList.setCellRenderer(new FlashcardRenderer());
        flashcardListScrollPane = new JScrollPane(flashcardJList);
        add(flashcardListScrollPane,BorderLayout.CENTER);

        flashcardJList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedIndex = flashcardJList.getSelectedIndex();
                if(selectedIndex != -1){
                    Flashcard card = flashcardModel.getElementAt(selectedIndex);

                    questionTextField.setText(card.getQuestion());
                    answerTextField.setText(card.getAnswer());
                }
                else{
                    clearTextFields();
                }
            }
        });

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
        changeButton = new JButton("Change");
        saveButton = new JButton("Save");
        backButton = new JButton("Back");
        removeButton = new JButton("Remove");

        buttonPanel.add(changeButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel,gbc);

        add(inputPanel,BorderLayout.SOUTH);

        changeButton.addActionListener(e -> {
            int selectedIndex = flashcardJList.getSelectedIndex();

            if(selectedIndex != -1){
                String newQuestion = questionTextField.getText();
                String newAnswer = answerTextField.getText();

                if(!newQuestion.isEmpty() && !newAnswer.isEmpty()) {
                    Flashcard card = flashcardModel.getElementAt(selectedIndex);

                    card.setQuestion(newQuestion);
                    card.setAnswer(newAnswer);

                    flashcardJList.repaint();
                }
                else{
                    JOptionPane.showMessageDialog(this,"Question and/or Answer cannot be empty.");
                }
            }
        });

        removeButton.addActionListener(e -> {
            int selectedIndex = flashcardJList.getSelectedIndex();

            if(selectedIndex != -1){
                int option = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this card?");
                if(option == JOptionPane.YES_OPTION){
                    flashcardModel.removeElementAt(selectedIndex);
                    flashcardJList.repaint();
                    clearTextFields();
                }
            }
            else{
                JOptionPane.showMessageDialog(this,"No card selected.");
            }
        });
    }

    public JButton getBackButton(){
        return backButton;
    }

    public JButton getSaveButton(){
        return saveButton;
    }

    public JLabel getDeckNameLabel(){
        return deckNameLabel;
    }

    @Override
    public String getNameForFile(){
        return deckNameLabel.getText();
    }

    @Override
    public DefaultListModel<Flashcard> getFlashcardModel(){
        return flashcardModel;
    }

    private void clearTextFields(){
        questionTextField.setText("");
        answerTextField.setText("");
    }
}
