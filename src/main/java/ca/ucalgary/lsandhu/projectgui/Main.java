package ca.ucalgary.lsandhu.projectgui;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Entry point for the Mood Journal application.
 * Initializes the journal, loads data from a CSV file, and starts the menu system.
 */
public class Main {

    /**
     * Runs the program.
     *
     * @param args Command-line arguments. Loads CSV if a file is given.
     */
    public static void main(String[] args) {

        // Create the journal to store all entries
        MoodJournal journal = new MoodJournal();

        // Load data from CSV if a file name is given
        if (args.length > 0) {
            String csvFile = args[0];
            FileHandler.loadFromCSV(journal, csvFile);
            System.out.println("Loaded previous data from " + csvFile);
        }

        // Start the menu for user interaction
        Menu.start(journal);
    }
}