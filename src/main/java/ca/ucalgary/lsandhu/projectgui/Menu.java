package ca.ucalgary.lsandhu.projectgui;

import java.util.*;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Handles the  menu system for the Mood Journal program.
 * Provides options to add entries, view data, save/load CSV, and get information.
 */
public class Menu {

    /**
     * Starts the menu loop and processes user input.
     *
     * @param journal The MoodJournal instance to operate on.
     */
    public static void start(MoodJournal journal) {
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {

            // Display menu options
            System.out.println("\nMood Journal Menu:");
            System.out.println("1. Add Mood Log Entry");
            System.out.println("2. Add Journal Reflection Entry");
            System.out.println("3. View All Journal Entries");
            System.out.println("4. View Entries for a Specific Date");
            System.out.println("5. View Mood Logs");
            System.out.println("6. View Journal Reflections Only");
            System.out.println("7. Show Average Mood Over Week");
            System.out.println("8. Show Average Mood Over Month");
            System.out.println("9. Show Most Frequent Emotions");
            System.out.println("10. Show Best and Worst Mood Days");
            System.out.println("11. State If Mood Is Increasing/Decreasing");
            System.out.println("12. Show Longest Positive and Negative Mood Streaks");
            System.out.println("13. Predict mood for the next day based on current trends");
            System.out.println("14. Recommend Coping Strategies for Low Moods");
            System.out.println("15. Save Journal to CSV");
            System.out.println("16. Load Journal from CSV");
            System.out.println("17. Exit Mood Journal");
            System.out.print("Enter your choice: ");

            // Get user choice
            int choice = scanner.nextInt();
            scanner.nextLine();

            // Handle menu options
            switch (choice) {
                case 1:
                    // Add a new mood log
                    addMoodLog(journal,scanner);
                    break;
                case 2:
                    // Add a new journal reflection
                    addJournalReflection(journal, scanner);
                    break;
                case 3:
                    // View all entries made
                    viewAllEntries(journal);
                    break;
                case 4:
                    // View entry of a specific date
                    viewEntriesByDate(journal, scanner);
                    break;
                case 5:
                    // Display all mood log entries
                    viewMoodLogs(journal);
                    break;
                case 6:
                    // Display all journal reflections
                    viewJournalReflections(journal);
                    break;
                case 7:
                    double weekly = journal.averageMoodWeek();
                    if (weekly == 0.0) System.out.println("No mood logs recorded.");
                    else System.out.println("Weekly average mood: " + weekly);
                    break;
                    // System.out.println("Weekly average: " + averageMoodWeek());
                case 8:
                    double monthly = journal.averageMoodMonth();
                    if (monthly == 0.0) System.out.println("No mood logs recorded.");
                    else System.out.println("Monthly average mood: " + monthly);
                    break;
                    // System.out.println("Monthly average: " + averageMoodMonth());
                case 9:
                    // Display the most frequent emotion
                    System.out.println(getMostFrequentEmotion(journal));
                    break;
                case 10:
                    System.out.println(journal.bestWorstMoodDays());
                    break;
                    // System.out.println(bestWorstMoodDays());
                case 11:
                    System.out.println(journal.moodTrend());
                    break;
                    // System.out.println(moodTrend());
                case 12:
                    // Calculate the highest positive and negative streaks 
                    System.out.println(longestMoodStreaks(journal));
                    break;
                case 13:
                    double predicted = journal.predictNextMood();
                    if (predicted == 0.0) System.out.println("Not enough data to predict.");
                    else System.out.println("Predicted next mood: " + predicted);
                    break;
                // System.out.println("Predicted next mood: " + predictNextMood());
                case 14:
                    // Recommend coping strategies based on low moods
                    System.out.println(recommendCopingStrategies(journal));
                    break;
                case 15:
                    // Save journal to CSV
                    System.out.print("Enter file name to save (e.g., journal.csv): ");
                    String saveFile = scanner.nextLine();
                    FileHandler.saveToCSV(journal, saveFile);
                    break;
                case 16:
                    // Load journal from CSV
                    System.out.print("Enter file name to load (e.g., journal.csv): ");
                    String loadFile = scanner.nextLine();
                    FileHandler.loadFromCSV(journal, loadFile);
                    break;
                case 17:
                    // Exit program
                    System.out.println("Exiting Mood Journal. Bye!");
                    running = false;
                    break;
                default:
                    // Invalid menu choice
                    System.out.println("Invalid choice.");
                    break;
            }

            // End loop if running is false
            if (!running) {
                break;
            }
        }
    }

    /**
     * Adds a new mood log entry to the journal.
     *
     * @param journal The MoodJournal instance.
     * @param scanner Scanner for user input.
     */
    public static void addMoodLog(MoodJournal journal, Scanner scanner) {
        // Prompt user for the date
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        // Prompt user for the mood rating
        System.out.print("Enter mood rating (1.0-10.0): ");
        double moodRating = scanner.nextDouble();
        scanner.nextLine();

        // Prompt user for number of emotions
        System.out.print("How many emotions? ");
        int num = scanner.nextInt();
        scanner.nextLine();

        // Collect valid emotions from the user
        ArrayList<Emotion> emotions = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("Enter emotion " + (i + 1) + "(HAPPY, SAD, ANXIOUS, EXCITED, ANGRY, CALM): ");
                String input = scanner.nextLine().toUpperCase().trim();
                try {
                    Emotion e = Emotion.valueOf(input); // Convert string to enum
                    emotions.add(e);
                    valid=true; // Input is valid
                } catch (IllegalArgumentException ex) {
                    // Invalid emotion entered
                    System.out.println("Invalid emotion. Skipping.Please enter one of the listed options.");
                }
            }
        }

        // Create the MoodLogEntry
        MoodLogEntry entry = new MoodLogEntry(date, moodRating, emotions);

        // Attempt to add entry to journal
        if (journal.addMoodLog(entry)) {
            System.out.println("Mood log added!");
        } else {
            System.out.println("Duplicate entry. Not added.");
        }
    }

    /**
     * Displays all mood log entries from the journal.
     *
     * @param journal The MoodJournal instance
     */
    public static void viewMoodLogs(MoodJournal journal) {
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        // Check if journal is empty
        if (entries.isEmpty()) {
            System.out.println("No mood logs recorded.");
            return;
        }

        // Print only MoodLogEntry entries
        for (JournalEntry entry : entries) {
            if (entry instanceof MoodLogEntry) {
                System.out.println(entry.displayEntry());
            }
        }
    }


    /**
     * Returns the most frequent emotion(s) in the journal.
     *
     * @param journal The MoodJournal instance
     * @return String listing the most frequent emotion(s) or a message if none exist
     */
    public static String getMostFrequentEmotion(MoodJournal journal) {
        HashMap<Emotion, Integer> frequency = new HashMap<>();

        // Count frequency of each emotion
        for (JournalEntry entry : journal.getAllEntries()) {
            if (entry instanceof MoodLogEntry moodEntry) {
                for (Emotion e : moodEntry.getEmotions()) {
                    frequency.put(e, frequency.getOrDefault(e, 0) + 1);
                }
            }
        }

        // No emotions recorded
        if (frequency.isEmpty()) {
            return "No emotions recorded yet.";
        }

        // Find max frequency
        int max = Collections.max(frequency.values());
        StringBuilder result = new StringBuilder("Most frequent emotion(s): ");
        for (Emotion e : frequency.keySet()) {
            if (frequency.get(e) == max) {
                result.append(e).append(" ");
            }
        }

        return result.toString();
    }

    /**
     * Prompts the user for a date and reflection text,
     * then adds a new JournalReflectionEntry to the journal.
     *
     * @param journal The MoodJournal instance.
     * @param scanner Scanner for user input.
     */
    public static void addJournalReflection(MoodJournal journal, Scanner scanner) {

        // Enter a date in the right format
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        // Enter the journal reflection text
        System.out.print("Enter your reflection: ");
        String reflection = scanner.nextLine();

        // Create a new JournalReflectionEntry object using the date and reflection text
        JournalReflectionEntry entry = new JournalReflectionEntry(date, reflection);
        journal.addJournalReflection(entry); // Add the new entry

        // Print a message to let the user know the entry has been saved
        System.out.println("Journal reflection added!");
    }

    /**
     * Displays all mood logs and journal reflection entries.
     * Prints each entry using its displayEntry() method.
     * If no entries exist, prints a message that nothing was found.
     *
     * @param journal The MoodJournal instance.
     */
    public static void viewAllEntries(MoodJournal journal) {

        // Get all entries from the journal
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        // If no entries exist, print a message and exit
        if (entries.isEmpty()) {
            System.out.println("No entries recorded.");
            return;
        }

        // Sort entries by date using compareTo() from JournalEntry
        Collections.sort(entries);

        // Loop through every entry and print them
        for (JournalEntry entry : entries) {
            System.out.println(entry.displayEntry());
        }
    }

    /**
     * Prompts the user for a date and displays all entries recorded on that date.
     * Uses the entriesByDate map for fast lookup.
     * If no entries exist for that date, prints a message that nothing was found.
     *
     * @param journal The MoodJournal instance.
     * @param scanner Scanner for user input.
     */
    public static void viewEntriesByDate(MoodJournal journal, Scanner scanner) {

        // Enter the date the user wants to look up
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        // Look up the date in the HashMap to get all entries for that date
        ArrayList<JournalEntry> entries = journal.getEntriesByDate().get(date);

        // If no entries exist, print message and exit
        if (entries == null || entries.isEmpty()) {
            System.out.println("No entries found for " + date);
            return;
        }

        // Loop through and print every entry for that date
        for (JournalEntry entry : entries) {
            System.out.println(entry.displayEntry());
        }
    }

    /**
     * Displays all journal reflection entries from the journal.
     * If no reflections exist, prints a message saying none were found.
     *
     * @param journal The MoodJournal instance.
     */
    public static void viewJournalReflections(MoodJournal journal) {

        // Get all entries from the journal
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        // Set the found to false for now
        boolean found = false;

        // Loop through all entries and only print the journal reflections
        for (JournalEntry entry : entries) {
            if (entry instanceof JournalReflectionEntry) {
                System.out.println(entry.displayEntry());
                found = true; // At least one reflection was found, so it's changed to true
            }
        }

        // If no reflection was found, print a message
        if (!found) {
            System.out.println("No journal reflections recorded.");
        }
    }

    /**
     * Finds and returns the longest positive and negative mood streaks.
     * A positive day is any day with a mood rating above 5.0.
     * A negative day is any day with a mood rating of 5.0 or below.
     * If no mood logs exist, returns a message saying none were found.
     *
     * @param journal The MoodJournal instance.
     * @return a String describing the longest positive and negative streaks
     */
    public static String longestMoodStreaks(MoodJournal journal) {

        // Collect only mood log entries
        ArrayList<MoodLogEntry> moodLogs = new ArrayList<>();
        for (JournalEntry entry : journal.getAllEntries()) {
            if (entry instanceof MoodLogEntry mood) {
                moodLogs.add(mood);
            }
        }

        // If no mood logs then exit with a message
        if (moodLogs.isEmpty()) return "No mood logs recorded.";

        // Set all the variables to 0
        int longestPositive = 0;
        int longestNegative = 0;
        int currentPositive = 0;
        int currentNegative = 0;

        int bestPositiveStart = 0;
        int bestNegativeStart = 0;
        int tempPositiveStart = 0;
        int tempNegativeStart = 0;

        // Loop through every mood log entry
        for (int i = 0; i < moodLogs.size(); i++) {

            // Above 5.0 is a positive day
            if (moodLogs.get(i).getMoodRating() > 5.0) {
                // Increase positive streak counter
                currentPositive++;
                // Reset negative streak counter
                currentNegative = 0;
                tempNegativeStart = i + 1; // Next negative streak should start from this number

                // Record the start
                if (currentPositive == 1) {
                    tempPositiveStart = i;
                }
                // If this streak is longer than the last one, update
                if (currentPositive > longestPositive) {
                    longestPositive = currentPositive;
                    bestPositiveStart = tempPositiveStart;
                }

            } else {
                // 5.0 or lower is a negative day

                // Increase negative streak counter
                currentNegative++;
                // Reset positive streak counter
                currentPositive = 0;
                tempPositiveStart = i + 1; // Next positive streak should start from this number

                // Record the start
                if (currentNegative == 1) {
                    tempNegativeStart = i;
                }
                // If this streak is longer than the last one, update
                if (currentNegative > longestNegative) {
                    longestNegative = currentNegative;
                    bestNegativeStart = tempNegativeStart;
                }
            }
        }

        // Write the positive result as a statement
        String positiveResult;
        if (longestPositive == 0) {
            positiveResult = "No positive streak found.";
        } else {
            positiveResult = longestPositive + " day(s) starting on " + moodLogs.get(bestPositiveStart).getDate();
        }

        // Writes the negative result as a statement
        String negativeResult;
        if (longestNegative == 0) {
            negativeResult = "No negative streak found.";
        } else {
            negativeResult = longestNegative + " day(s) starting on " + moodLogs.get(bestNegativeStart).getDate();
        }

        // Return the longest positive and negative streaks
        return "Longest positive streak: " + positiveResult
                + "\nLongest negative streak: " + negativeResult;
    }

    /**
     * Returns coping strategies for low mood entries.
     *
     * @param journal The MoodJournal instance
     * @return String with detected low moods and recommended strategies
     */
    public static String recommendCopingStrategies(MoodJournal journal) {

        ArrayList<JournalEntry> entries = journal.getAllEntries();

        // No mood entries recorded
        if (entries.isEmpty()) {
            return "No mood logs recorded.";
        }

        // Find low mood entries (<=3.0)
        StringBuilder result = new StringBuilder();
        boolean lowMoodFound = false;

        for (JournalEntry entry : entries) {
            if (entry instanceof MoodLogEntry moodEntry) {

                if (moodEntry.getMoodRating() <= 3.0) {
                    result.append("Low mood detected on ")
                            .append(moodEntry.getDate())
                            .append(" (Mood: ")
                            .append(moodEntry.getMoodRating())
                            .append(")\n");

                    lowMoodFound = true;
                }
            }
        }

        // If no low moods, give positive message
        if (!lowMoodFound) {
            return "No low moods detected. Keep up the good habits!";
        }

        // Append recommended coping strategies
        result.append("Recommended coping strategies:\n")
                .append("Talk to a friend or family member\n")
                .append("Take a walk or do light exercise\n")
                .append("Practice deep breathing or meditation\n")
                .append("Write in your journal about your feelings\n")
                .append("Get enough sleep and eat regularly\n");

        return result.toString();
    }

   }