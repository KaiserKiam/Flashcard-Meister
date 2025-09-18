package gui;

import logic.Flashcard;

import javax.swing.DefaultListModel;

/**
 * Allows a method to be run in the MainFrame on any Panel that requires save functionality
 */
public interface SavablePanel {
        String getNameForFile();
        DefaultListModel<Flashcard> getFlashcardModel();
    }

