package gui;

import logic.Flashcard;
import javax.swing.*;
import java.awt.*;

/**
 * Allows the flashcards to be presented in a more elegant way.
 */
public class FlashcardRenderer extends JPanel implements ListCellRenderer<Flashcard> {
    JLabel questionLabel;
    JLabel answerLabel;

    public FlashcardRenderer(){
        setLayout(new BorderLayout());
        questionLabel = new JLabel();
        answerLabel = new JLabel();
        add(questionLabel,BorderLayout.NORTH);
        add(answerLabel,BorderLayout.SOUTH);
        setOpaque(true);
    }
/* Learned the question mark in the method signature is called a wildcard and is used to say the
method can call flashcards of Flashcard or any potential subclasses of Flashcard. I just had Flashcard
the cellRenderer method would only be able to call on methods in the superclass
 */
    @Override
    public Component getListCellRendererComponent(JList<? extends Flashcard> list, Flashcard card,
                                                  int index, boolean isSelected, boolean cellHasFocus){
        questionLabel.setText("Q: " + card.getQuestion());
        answerLabel.setText("A: " + card.getAnswer());

        if(isSelected){
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
            questionLabel.setForeground(list.getSelectionForeground());
            answerLabel.setForeground(list.getSelectionForeground());
        }
        else {
            setBackground(list.getBackground());
            setForeground(list.getForeground());
            questionLabel.setForeground(list.getForeground());
            answerLabel.setForeground(list.getForeground());
        }

        return this;
    }
}
