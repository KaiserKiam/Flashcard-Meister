package logic;

import java.io.*;

/**
 * Manages the file input and output for any given flashcard deck
 */
public  class DeckIOHandler {
    public static void saveDeck(Deck deck, String fileName) {
        String folderPath = "decks";

        try {
            File directory = new File(folderPath);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            File file = new File(directory, (fileName + ".txt"));

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (Flashcard card : deck.getCards()) {
                    writer.write(card.getQuestion() + ";;" + card.getAnswer());
                    writer.newLine();
                }
                System.out.println("File saved Successfully to: " + file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Error Saving File: " + e.getMessage());
        }
    }

    public static Deck loadDeck(String fileName){
        Deck deck = new Deck();
        try(BufferedReader reader = new BufferedReader(new FileReader((fileName + ".txt")))){
            String line;
            while((line = reader.readLine()) != null){
                String[] cardParts = line.split(";;");
                if(cardParts.length == 2){
                    Flashcard card = new Flashcard(cardParts[0], cardParts[1]);
                    deck.addFlashcard(card);
                }
            }
            System.out.println("Deck Is Loaded");
        }
        catch(IOException e){
            System.out.println("Could not open file: " + e.getMessage());
        }
        return deck;
    }
}
