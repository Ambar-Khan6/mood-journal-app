package ca.ucalgary.lsandhu.projectgui;

import java.io.*;
import java.util.ArrayList;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Handles saving and loading MoodJournal data to and from CSV files.
 */
public class FileHandler {

    /**
     * Saves all entries from the MoodJournal to a CSV file.
     *
     * @param journal  the MoodJournal containing all entries
     * @param fileName the CSV file name to save the data
     */
    public static void saveToCSV(MoodJournal journal, String fileName) {
        try (PrintWriter writer = new PrintWriter(new File(fileName))) {

            // Loop through all journal entries
            for (JournalEntry entry : journal.getAllEntries()) {

                // Determine type of entry: mood log or reflection
                String type = entry instanceof MoodLogEntry ? "MOOD" : "REFLECTION";

                // Start building CSV line with type and date
                StringBuilder line = new StringBuilder(type + "," + entry.getDate());

                // If it's a MoodLogEntry, append mood rating and emotions
                if (entry instanceof MoodLogEntry mood) {
                    line.append(",").append(mood.getMoodRating());

                    for (Emotion e : mood.getEmotions()) {
                        line.append(",").append(e);
                    }

                }

                // If it's a JournalReflectionEntry, append the reflection text
                else if (entry instanceof JournalReflectionEntry reflection) {

                    // Escape commas in the reflection text to avoid CSV issues
                    String safeText = reflection.getReflectionText().replace(",", ";");
                    line.append(",").append(safeText);
                }

                // Write the line to the CSV file
                writer.println(line.toString());
            }

            System.out.println("Journal saved to " + fileName);

        } catch (FileNotFoundException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    /**
     * Loads entries from a CSV file and adds them to the MoodJournal.
     *
     * @param journal  the MoodJournal to populate
     * @param fileName the CSV file to read from
     */
    public static void loadFromCSV(MoodJournal journal, String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            // Read file line by line
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                // Extract entry type and date
                String type = parts[0];
                String date = parts[1];

                // If mood log, extract rating and emotions
                if (type.equals("MOOD")) {
                    double moodRating = Double.parseDouble(parts[2]);
                    ArrayList<Emotion> emotions = new ArrayList<>();

                    // Read all emotions for this entry
                    for (int i = 3; i < parts.length; i++) {
                        emotions.add(Emotion.valueOf(parts[i]));
                    }

                    // Create a new MoodLogEntry and add it to the journal
                    MoodLogEntry moodEntry = new MoodLogEntry(date, moodRating, emotions);
                    journal.addMoodLog(moodEntry);
                }

                // Load JournalReflectionEntry
                else if (type.equals("REFLECTION")) {

                    // Join remaining parts in case reflection text contained commas
                    StringBuilder reflectionText = new StringBuilder();

                    for (int i = 2; i < parts.length; i++) {
                        if (i > 2) reflectionText.append(","); // restore any commas replaced
                        reflectionText.append(parts[i]);
                    }

                    JournalReflectionEntry reflectionEntry = new JournalReflectionEntry(date, reflectionText.toString());


                    journal.addJournalReflection(reflectionEntry);
                }

            }

            System.out.println("Journal loaded from " + fileName);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}