package gui;

import logic.ApplicationManager;
import logic.Flashcard;
import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Holds the view of files that can be loaded as a flashcard deck and contains methods that prepare
 * the panel for data display.
 */
public class ImportPanel extends JPanel {
    private ApplicationManager appManager;
    private JPanel deckListPanel;
    private JPanel previewCardsPanel;
    private JSplitPane splitPane;

    //logic.Deck File List Components
    private DefaultListModel<String> deckNameModel;
    private JList<String> deckNameList;
    private JScrollPane deckListScrollPane;
    private JLabel deckListLabel;


    //Card Preview Components
    private JTextArea previewTextArea;
    private JScrollPane previewScrollPane;
    private JLabel previewLabel;


    //Options Components
    private JPanel buttonPanel;
    private JButton backButton;
    private JButton chooseButton;

    public ImportPanel(ApplicationManager appManager){
        this.appManager = appManager;
        setLayout(new BorderLayout());

        deckListPanel = new JPanel();
        deckListPanel.setLayout(new BorderLayout());

        deckListLabel = new JLabel("Choose a Deck:");
        deckListLabel.setHorizontalAlignment(SwingConstants.CENTER);
        deckListPanel.add(deckListLabel, BorderLayout.NORTH);

        deckNameModel = new DefaultListModel<>();
        deckNameList = new JList<>(deckNameModel);
        deckNameList.setFont(new Font("Arial",Font.BOLD,24));
        deckNameList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //will display the cards inside the selected file
        deckNameList.addListSelectionListener(e -> {
            if(!e.getValueIsAdjusting()){
                String selectedDeck = deckNameList.getSelectedValue();
                displayDeckPreview(selectedDeck);
            }
        });
        deckListScrollPane = new JScrollPane(deckNameList);
        deckListPanel.add(deckListScrollPane, BorderLayout.CENTER);

        previewCardsPanel = new JPanel();
        previewCardsPanel.setLayout(new BorderLayout());
        previewLabel = new JLabel("Card Preview");
        previewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        previewCardsPanel.add(previewLabel, BorderLayout.NORTH);

        previewTextArea = new JTextArea("");
        previewTextArea.setEditable(false);
        previewScrollPane = new JScrollPane(previewTextArea);
        previewCardsPanel.add(previewScrollPane, BorderLayout.CENTER);

        buttonPanel = new JPanel(new GridLayout(1,2));
        backButton = new JButton("Return to Menu");
        chooseButton = new JButton("Confirm");
        chooseButton.setEnabled(false);
        buttonPanel.add(chooseButton);
        buttonPanel.add(backButton);

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, deckListPanel, previewCardsPanel);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerLocation(0.5);

        populateDeckList();

        add(splitPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getChooseButton(){
        return chooseButton;
    }

    /**
     * Adds all the files contained in the decks folder to the view
     */
    private void populateDeckList(){
        deckNameModel.clear();
        File folder = new File(ApplicationManager.FOLDER);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if(files != null){
            for(File file : files){
                String fileName = file.getName().replace(".txt", "");
                deckNameModel.addElement(fileName);
            }
        }
        else{
            previewTextArea.setText("decks folder was not found or is empty");
        }
        chooseButton.setEnabled(false);
    }

    /**
     * Shows a preview of all the flashcards in the selected deck
     * @param deckName the name of the deck selected
     */
    private void displayDeckPreview(String deckName){
        appManager.loadDeck(deckName);
        StringBuilder previewText = new StringBuilder();


        if(appManager.getCards() != null){
            if(appManager.getCards().isEmpty()){
                previewText.append("Deck is empty");
                chooseButton.setEnabled(false);
            }
            else{
                for(Flashcard card : appManager.getCards()){
                    previewText.append("Q: ").append(card.getQuestion()).append("\n");
                    previewText.append("A: ").append(card.getAnswer()).append("\n");
                    previewText.append("--------------------\n");
                    chooseButton.setEnabled(true);
                }
            }
        }
        else{
            previewText.append("Error loading deck");
            chooseButton.setEnabled(false);
        }
        previewTextArea.setText(previewText.toString());
        previewTextArea.setCaretPosition(0);
    }

    public void refreshDeckList(){
        populateDeckList();
    }
}
