package ca.ucalgary.lsandhu.projectgui;

import java.util.*;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Represents a mood journal that stores all journal entries,
 * organizes them by date, and tracks the frequency of emotions.
 */
public class MoodJournal {

    // List of all journal entries (both mood logs and reflections)
    private final ArrayList<JournalEntry> allEntries = new ArrayList<>();

    // Maps each date to a list of journal entries for that date
    private final HashMap<String, ArrayList<JournalEntry>> entriesByDate = new HashMap<>();

    // Maps each emotion to its total frequency across all mood logs
    private final HashMap<Emotion, Integer> emotionFrequency = new HashMap<>();

    /**
     * Returns all journal entries in the order they were added.
     *
     * @return list of all journal entries
     */
    public ArrayList<JournalEntry> getAllEntries() {
        return allEntries;
    }

    /**
     * Returns a map of dates to journal entries recorded on that date.
     *
     * @return map of date -> list of journal entries
     */
    public HashMap<String, ArrayList<JournalEntry>> getEntriesByDate() {
        return entriesByDate;
    }

    /**
     * Returns the frequency of each emotion recorded in the mood logs.
     *
     * @return map of emotion -> count
     */
    public HashMap<Emotion, Integer> getEmotionFrequency() {
        return emotionFrequency;
    }

    /**
     * Adds a new MoodLogEntry to the journal if its not a duplicate.
     * Updates the allEntries list, entriesByDate map, and emotion frequency map.
     *
     * @param entry the MoodLogEntry to add
     */
    public boolean addMoodLog(MoodLogEntry entry) {

        // Check if the entry already exists (using equals)
        if (allEntries.contains(entry)) {
            return false;
        }

        // Add to list of all entries
        allEntries.add(entry);

        // Add to map of entries by date
        entriesByDate.putIfAbsent(entry.getDate(), new ArrayList<>());
        entriesByDate.get(entry.getDate()).add(entry);

        // Update emotion frequency map
        for (Emotion e : entry.getEmotions()) {
            emotionFrequency.put(e, emotionFrequency.getOrDefault(e, 0) + 1);
        }

        return true;
    }

    /**
     * Adds a new JournalReflectionEntry to the journal.
     * Updates the allEntries list and entriesByDate map.
     *
     * @param entry the JournalReflectionEntry to add
     */
    public void addJournalReflection(JournalReflectionEntry entry) {

        // Add to list of all entries
        allEntries.add(entry);

        // Add to map of entries by date
        entriesByDate.putIfAbsent(entry.getDate(), new ArrayList<>());
        entriesByDate.get(entry.getDate()).add(entry);
    }

    /**
     * Calculates the average mood rating over the most recent 7 mood log entries.
     * If fewer than 7 entries exist, averages all available entries.
     *
     * @return average mood as a double, or 0.0 if no mood logs exist
     */
    public double averageMoodWeek() {
        // Create a list to store only the mood ratings
        ArrayList<Double> ratings = new ArrayList<>();
        // Loop through all entries and collect only MoodLogEntry ratings
        for (JournalEntry entry : allEntries) {
            if (entry instanceof MoodLogEntry mood) {
                ratings.add(mood.getMoodRating());
            }
        }
        // If no mood logs exist, return 0.0
        if (ratings.isEmpty()) return 0.0;
        // Use at most the last 7 entries, or fewer if not enough data
        int count = Math.min(7, ratings.size());
        double sum = 0;
        for (int i = ratings.size() - count; i < ratings.size(); i++) {
            sum += ratings.get(i);
        }
        // Divide total by count to get the average
        return sum / count;
    }

    /**
     * Calculates the average mood rating over all recorded mood log entries.
     *
     * @return average mood as a double, or 0.0 if no mood logs exist
     */
    public double averageMoodMonth() {
        double sum = 0;
        int count = 0;
        // Loop through all entries and sum up mood ratings
        for (JournalEntry entry : allEntries) {
            if (entry instanceof MoodLogEntry mood) {
                sum += mood.getMoodRating();
                count++;
            }
        }
        // If no mood logs exist, return 0.0
        if (count == 0) return 0.0;
        // Divide total by number of entries to get the average
        return sum / count;
    }

    /**
     * Finds the best (highest) and worst (lowest) mood log entries by date.
     *
     * @return a String describing the best and worst mood days,
     *         or a message if no mood logs exist
     */
    public String bestWorstMoodDays() {
        // Track the best and worst entries found so far
        MoodLogEntry best = null;
        MoodLogEntry worst = null;
        // Loop through all entries to find the highest and lowest mood ratings
        for (JournalEntry entry : allEntries) {
            if (entry instanceof MoodLogEntry mood) {
                if (best == null || mood.getMoodRating() > best.getMoodRating()) best = mood;
                if (worst == null || mood.getMoodRating() < worst.getMoodRating()) worst = mood;
            }
        }
        // If no mood logs were found, return a message
        if (best == null) return "No mood logs recorded.";
        // Return the best and worst mood days with their dates and ratings
        return "Best mood: " + best.getDate() + " (" + best.getMoodRating() + ")"
                + "\nWorst mood: " + worst.getDate() + " (" + worst.getMoodRating() + ")";
    }

    /**
     * Compares the last two mood log entries to determine if mood is
     * increasing, decreasing, or the same.
     *
     * @return a String describing the mood trend, or a message if not enough data
     */
    public String moodTrend() {
        // Collect only MoodLogEntry objects into a separate list
        ArrayList<MoodLogEntry> moodLogs = new ArrayList<>();
        for (JournalEntry entry : allEntries) {
            if (entry instanceof MoodLogEntry mood) {
                moodLogs.add(mood);
            }
        }
        // Need at least 2 entries to compare
        if (moodLogs.size() < 2) return "Not enough data to determine trend.";
        // Get the most recent and second most recent mood ratings
        double last = moodLogs.get(moodLogs.size() - 1).getMoodRating();
        double prev = moodLogs.get(moodLogs.size() - 2).getMoodRating();
        // Compare the two most recent entries to determine the trend
        if (last > prev) return "Mood is increasing.";
        if (last < prev) return "Mood is decreasing.";
        return "Mood stayed the same.";
    }

    /**
     * Predicts the next day's mood based on the weekly average.
     *
     * @return predicted mood as a double
     */
    public double predictNextMood() {
        // Use the weekly average as the predicted mood for the next day
        return averageMoodWeek();
    }
}






//OLD CODE

//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Scanner;
//
// /**
//@Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
//@Date: 2 March 2026
//@Tutorial: T08
// * <p>
// * Mood Journal.
// * Tracks mood ratings, emotions, and journal reflections for different dates.
// */
//public class MoodJournal {
//
//    // Lists to store dates, mood ratings, and emotion
//    static ArrayList<String> dates = new ArrayList<>();
//    static ArrayList<Double> moodRatings = new ArrayList<>();
//    static ArrayList<ArrayList<String>> emotionsList = new ArrayList<>();
//
//    // Stores how many times each emotion occurs
//    static HashMap<String, Integer> emotionFrequency = new HashMap<>();
//
//    // Stores dates for journal reflections
//    static ArrayList<String> reflectionDates = new ArrayList<>();
//
//    // Stores reflection texts
//    static ArrayList<String> reflectionTexts = new ArrayList<>();
//
//    // Maps a date to all entries (mood logs + reflections)
//    static HashMap<String, ArrayList<String>> entriesByDate = new HashMap<>();
//
//    // Scanner object to read user input
//    static final Scanner scanner = new Scanner(System.in);
//
//    static void main(String[] args) {
//
//        boolean running = true;
//
//        // Menu
//        while (running) {
//
//            System.out.println("\nMood Journal Menu:");
//            System.out.println("1. Add Mood Log Entry");
//            System.out.println("2. Add Journal Reflection Entry");
//            System.out.println("3. View All Journal Entries");
//            System.out.println("4. View Entries for a Specific Date");
//            System.out.println("5. View Mood Logs");
//            System.out.println("6. View Journal Reflections Only");
//            System.out.println("7. Show Average Mood Over Week");
//            System.out.println("8. Show Average Mood Over Month");
//            System.out.println("9. Show Most Frequent Emotions");
//            System.out.println("10. Show Best and Worst Mood Days");
//            System.out.println("11. State If Mood Is Increasing/Decreasing");
//            System.out.println("12. Show Longest Positive and Negative Mood Streaks");
//            System.out.println("13. Predict mood for the next day based on current trends");
//            System.out.println("14. Recommend Coping Strategies for Low Moods");
//            System.out.println("15. Exit Mood Journal");
//            System.out.print("Enter your choice: ");
//
//            // Get user choice
//            int choice = scanner.nextInt();
//            scanner.nextLine();
//
//            // Handle menu options
//            if (choice == 1) {
//                addMoodLog();
//            }
//            else if (choice == 2) {
//                addJournalReflection();
//            }
//            else if (choice == 3) {
//                viewAllEntries();
//            }
//            else if (choice == 4) {
//                viewEntriesByDate();
//            }
//            else if (choice == 5) {
//                viewMoodLogs();
//            }
//            else if (choice == 6) {
//                viewJournalReflections();
//            }
//            else if (choice == 7) {
//                System.out.println("Weekly average: " + averageMoodWeek());
//            }
//            else if (choice == 8) {
//                System.out.println("Monthly average: " + averageMoodMonth());
//            }
//            else if (choice == 9) {
//                System.out.println(getMostFrequentEmotion());
//            }
//            else if (choice == 10) {
//                System.out.println(bestWorstMoodDays());
//            }
//            else if (choice == 11) {
//                System.out.println(moodTrend());
//            }
//            else if (choice == 12) {
//                System.out.println(longestMoodStreaks());
//            }
//            else if (choice == 13) {
//                System.out.println("Predicted next mood: " + predictNextMood());
//            }
//            else if (choice == 14) {
//                System.out.println(recommendCopingStrategies());
//            }
//            else if (choice == 15) {
//                System.out.println("Exiting Mood Journal. Bye!");
//                running = false;
//            }
//            else {
//                System.out.println("Invalid choice.");
//            }
//        }
//    }
//
//    /**
//     * Adds a mood log entry.
//     * Asks the user for date, mood rating, and emotions.
//     * Updates the main lists and the emotion frequency map.
//     */
//    public static void addMoodLog() {
//
//        // Prompt user for the date of the entry
//        System.out.print("Enter date: ");
//        String date = scanner.nextLine();
//
//        // Prompt user for mood rating
//        System.out.print("Enter mood rating (1.0-10.0): ");
//        double mood = scanner.nextDouble();
//        scanner.nextLine();
//
//        // Ask how many emotions the user wants to enter
//        System.out.print("How many emotions? ");
//        int num = scanner.nextInt();
//        scanner.nextLine();
//
//        // List to store emotions for this entry
//        ArrayList<String> emotions = new ArrayList<>();
//
//        for (int i = 0; i < num; i++) {
//            System.out.print("Enter emotion " + (i + 1) + ": ");
//            String e = scanner.nextLine();
//
//            // Add emotion to this entry's emotion list
//            emotions.add(e);
//
//            // Update frequency map
//            emotionFrequency.put(e, emotionFrequency.getOrDefault(e, 0) + 1);
//        }
//
//        // Store entry data in main tracking lists
//        dates.add(date);
//        moodRatings.add(mood);
//        emotionsList.add(emotions);
//
//        // Create a summary string for viewing later
//        String summary = "[Mood Log] Rating: "+ mood +", Emotions: "+ emotions;
//
//        // If this date does not yet exist in the map, create a new list
//        if (!entriesByDate.containsKey(date)) {
//            entriesByDate.put(date, new ArrayList<>());
//        }
//
//        // Add the summary to the list of entries for that date
//        entriesByDate.get(date).add(summary);
//
//        // Confirmation message
//        System.out.println("Mood log added!");
//    }
//
//    /**
//     * Adds a journal reflection.
//     * Asks the user for date and their reflection entry.
//     * Saves the date to reflectionDates and text to reflectionTexts.
//     * Saves a summary to entriesByDate under the given date.
//     */
//    public static void addJournalReflection()
//    {
//
//        // Ask the user to enter a date
//        System.out.print("Enter date: ");
//        String date = scanner.nextLine();
//
//        // User inputs their reflection
//        System.out.print("Enter your reflection: ");
//        String reflection = scanner.nextLine();
//
//        // Dates and reflection texts are added to their array lists
//        reflectionDates.add(date);
//        reflectionTexts.add(reflection);
//
//        // Also saves the entry in entriesByDate method
//        String summary = "[Reflection] " + reflection;
//        if (!entriesByDate.containsKey(date)) {
//            entriesByDate.put(date, new ArrayList<>());
//        }
//        entriesByDate.get(date).add(summary);
//
//        System.out.println("Journal reflection added!");
//    }
//
//    /**
//     * Displays all the mood and journal entries.
//     * Prints date, mood, emotion and reflection for each date recorded.
//     * If both lists are empty, prints a message saying no entries were found.
//     */
//    public static void viewAllEntries()
//    {
//        // Set hasEntries to be false
//        boolean hasEntries = false;
//
//        System.out.println("\n--- ALL MOOD LOGS ---");
//        // If dates is NOT empty
//        if (!dates.isEmpty())
//        {
//            hasEntries =  true;
//            // Go through every date and get all the mood logs
//            for (int i = 0; i < dates.size(); i++)
//            {
//                System.out.println("Date: " + dates.get(i)
//                        +", Mood: " + moodRatings.get(i)
//                        +", Emotions: " + emotionsList.get(i));
//            }
//        }
//        else
//        {
//            System.out.println("No mood logs recorded.");
//        }
//
//        System.out.println("\n--- ALL JOURNAL REFLECTIONS ---");
//        // If reflectionDates is NOT empty
//        if (!reflectionDates.isEmpty())
//        {
//            hasEntries = true;
//            // Go through every date and get all journal reflections
//            for (int i = 0; i < reflectionDates.size(); i++) {
//                System.out.println("Date: " + reflectionDates.get(i)
//                        + ", Reflection: " + reflectionTexts.get(i));
//            }
//        }
//        else
//        {
//            System.out.println("No journal reflections recorded.");
//        }
//         if (!hasEntries)
//         {
//             System.out.println("No entries found at all.");
//         }
//
//    }
//
//    /**
//     * Displays entry for a specific date.
//     * User inputs the date of the log.
//     * Looks it up in entriesByDate.
//     * If it doesn't exist, returns a message.
//     * If it exists, shows all the mood and journal entries for that date.
//     */
//    public static void viewEntriesByDate()
//    {
//        // User inputs a date
//        System.out.print("Enter date to search: ");
//        String date = scanner.nextLine();
//
//        // The date is looked up in the array list
//        ArrayList<String> entries = entriesByDate.get(date);
//
//        // If there is no entry for that day or entries is empty
//        if (entries == null || entries.isEmpty())
//        {
//            System.out.println("No entries found for "+ date);
//        }
//        else
//        {
//            System.out.println("Entries for "+ date+ ":");
//            // Goes through every entry for that date
//            for (int i = 0; i < entries.size(); i++)
//            {
//                System.out.println("  - " + entries.get(i));
//            }
//        }
//    }
//
//    /**
//     * Displays all recorded mood logs.
//     * Prints date, mood rating, and emotions for each log.
//     */
//    public static void viewMoodLogs() {
//
//        // Check if any logs exist
//        if (dates.isEmpty()) {
//
//            // If no entries exist, inform the user and exit method
//            System.out.println("No mood logs recorded.");
//            return;
//        }
//
//        // Loop through all stored mood log entries
//        for (int i = 0; i < dates.size(); i++) {
//
//            // Print the date, corresponding mood rating, and list of emotions for each entry
//            System.out.println("Date: " + dates.get(i)
//                    + ", Mood: " + moodRatings.get(i)
//                    + ", Emotions: " + emotionsList.get(i));
//        }
//    }
//
//    /**
//     * Displays all recorded journal reflections.
//     * Prints date and reflection entry for each log.
//     * If no reflections exist, prints a message saying none were found.
//     */
//    public static void viewJournalReflections()
//    {
//        // Check if reflectionDates is empty
//        if (reflectionDates.isEmpty())
//        {
//            System.out.println("No journal reflections recorded.");
//            return;
//        }
//
//        // Go through all the reflection dates
//        for (int i = 0; i < reflectionDates.size(); i++)
//        {
//            // Prints out all the journal reflections with its date
//            System.out.println("Date: "+ reflectionDates.get(i)
//                    +", Reflection: "+ reflectionTexts.get(i));
//        }
//    }
//
//    // Calculates the average mood for the past 7 days
//    /**
//     * Finds the average mood for the last 7 days.
//     * If there are fewer than 7 entries, it just uses whatever is available.
//     * If no moods have been recorded yet, it prints a message and returns 0.
//     *
//     * @return the average of the most recent up-to-7 mood ratings,
//     *         or 0 if the list is empty
//     */
//    public static double averageMoodWeek() {
//
//        if (moodRatings.isEmpty()) {
//            System.out.println("No emotions recorded yet.");
//            return 0;
//        }
//        int count = Math.min(7, moodRatings.size());
//        double sum = 0;
//
//        for (int i = moodRatings.size() - count; i < moodRatings.size(); i++) {
//            sum += moodRatings.get(i);
//        }
//
//        return sum / count;
//    }
//
//    /**
//     * Finds the overall average mood based on all recorded entries.
//     * If there are no moods stored, it prints a message and returns 0.
//     *
//     * @return the average mood for all entries, or 0 if there is no data
//     */
//
//    public static double averageMoodMonth() {
//
//        if (moodRatings.isEmpty()){
//            System.out.println("No emotions recorded yet.");
//        return 0;
//    }
//
//        double sum = 0;
//
//        for (double mood : moodRatings) {
//            sum += mood;
//        }
//
//        return sum / moodRatings.size();
//    }
//
//    /**
//     * Returns the most frequent emotions across all mood logs.
//     * If no emotions exist, returns a message.
//     *
//     * @return a String containing the most frequent emotions across all logs,
//     *         or an appropriate message if no emotions are recorded
//     */
//    public static String getMostFrequentEmotion() {
//
//        // If no emotions have been logged, return a message
//        if (emotionFrequency.isEmpty()) {
//            return "No emotions recorded yet.";
//        }
//
//        // Variable to store the highest frequency found so far
//        int max = 0;
//
//        // Find max frequency
//        for (int count : emotionFrequency.values()) {
//            if (count > max) {
//                max = count;
//            }
//        }
//
//        // Build a multi-line result string
//        StringBuilder result = new StringBuilder();
//
//        result.append("Most frequent emotion(s): ");
//
//        // Collect all emotions with max frequency
//        for (String emotion : emotionFrequency.keySet()) {
//            if (emotionFrequency.get(emotion) == max) {
//                result.append(emotion).append(" ");
//            }
//        }
//
//        // Return final result
//        return result.toString();
//    }
//
//    // Finds the best and worst mood entries
//    /**
//     * Looks through the stored mood ratings and finds the best and worst days.
//     * It keeps track of both the mood values and the positions where they occurred.
//     * If there are no mood logs yet, it returns a message instead.
//     *
//     * @return a summary showing the highest and lowest mood and the days they happened,
//     *         or a message if no data is available
//     */
//    public static String bestWorstMoodDays() {
//
//        if (moodRatings.isEmpty()) return "No mood logs recorded.";
//
//        double best = moodRatings.get(0);
//        double worst = moodRatings.get(0);
//        int bestIndex = 0;
//        int worstIndex = 0;
//
//        for (int i = 1; i < moodRatings.size(); i++) {
//
//            if (moodRatings.get(i) > best) {
//                best = moodRatings.get(i);
//                bestIndex = i;
//            }
//
//            if (moodRatings.get(i) < worst) {
//                worst = moodRatings.get(i);
//                worstIndex = i;
//            }
//        }
//
//        return "Best mood: " + dates.get(bestIndex) + " (" + best + ")"
//                + "\nWorst mood: " + dates.get(worstIndex) + " (" + worst + ")";
//    }
//
//    // Predicts the next day's mood based on recent trend
//    /**
//     * Checks the most recent mood entries to see the short-term trend.
//     * It compares the last recorded mood with the one before it to decide
//     * whether the mood is going up, going down, or staying the same.
//     * If there isn’t enough data to compare, it returns a message.
//     *
//     * @return a string describing the mood trend, or "Not enough data."
//     *         if fewer than two mood ratings exist
//     */
//    public static String moodTrend() {
//
//        if (moodRatings.size() < 2) return "Not enough data.";
//
//        double last = moodRatings.get(moodRatings.size() - 1);
//        double prev = moodRatings.get(moodRatings.size() - 2);
//
//        if (last > prev) return "Mood is increasing";
//        if (last < prev) return "Mood is decreasing";
//        return "Mood stayed the same";
//    }
//
//    /**
//     * Calculates longest positive and negative mood streaks.
//     * A "positive" day = mood above 5.0.
//     * A "negative" day = mood below 5.0.
//     * Returns a message with the length and start date of each streak.
//     * If no mood logs exist, returns "No mood logs recorded."
//     *
//     * @return a String describing the longest positive and negative streaks
//     */
//    public static String longestMoodStreaks() {
//
//        if (moodRatings.isEmpty()) return "No mood logs recorded.";
//
//        // Set all the variables to 0
//        int longestPositive = 0;
//        int longestNegative = 0;
//        int currentPositive = 0;
//        int currentNegative = 0;
//
//        int bestPositiveStart = 0;
//        int bestNegativeStart = 0;
//        int tempPositiveStart = 0;
//        int tempNegativeStart = 0;
//
//        for (int i = 0; i < moodRatings.size(); i++) {
//
//            if (moodRatings.get(i) > 5.0) {
//                // This day is positive
//                currentPositive++;
//                // Then set the negative counter back to 0
//                currentNegative = 0;
//                // If negative streak starts again it'll start from the last number +1
//                tempNegativeStart = i + 1;
//
//                if (currentPositive == 1) {
//                    // Record where positive streak breaks
//                    tempPositiveStart = i;
//                }
//                if (currentPositive > longestPositive) {
//                    longestPositive = currentPositive;
//                    bestPositiveStart = tempPositiveStart;
//                }
//
//            } else {
//                // This day is negative
//                currentNegative++;
//                // Reset the positive counter
//                currentPositive = 0;
//                // When positive streak starts again it'll start from here
//                tempPositiveStart = i + 1;
//
//                if (currentNegative == 1) {
//                    // Record where positive streak breaks
//                    tempNegativeStart = i;
//                }
//                if (currentNegative > longestNegative) {
//                    longestNegative = currentNegative;
//                    bestNegativeStart = tempNegativeStart;
//                }
//            }
//        }
//
//        // Writes the positive result as a statement
//        String positiveResult;
//        if (longestPositive == 0) {
//            positiveResult = "No positive streak found.";
//        } else {
//            positiveResult = longestPositive + " day(s) starting on " + dates.get(bestPositiveStart);
//        }
//
//        // Writes the negative result as a statement
//        String negativeResult;
//        if (longestNegative == 0) {
//            negativeResult = "No negative streak found.";
//        } else {
//            negativeResult = longestNegative + " day(s) starting on " + dates.get(bestNegativeStart);
//        }
//
//        // Returns the longest positive and negative streaks
//        return "Longest positive streak: " + positiveResult
//                + "\nLongest negative streak: " + negativeResult;
//    }
//
//    /**
//     * Returns a predicted mood for the next day using the weekly average.
//     *
//     * @return predicted next mood value
//     */
//
//    public static double predictNextMood() {
//        return averageMoodWeek();
//    }
//
//    /**
//     * Returns coping strategy recommendations for low moods.
//     * If no mood logs exist, returns a message.
//     * If no low moods (<= 3.0) are found, returns a positive message.
//     * Otherwise, returns a string with recommended coping strategies.
//     *
//     * @return a String containing coping strategy recommendations or an
//     *         appropriate message if no low moods or no logs are found
//     */
//    public static String recommendCopingStrategies() {
//
//        // If no mood logs exist, return a message
//        if (moodRatings.isEmpty()) {
//            return "No mood logs recorded.";
//        }
//
//        // Build a multi-line result string
//        StringBuilder result = new StringBuilder();
//
//        // Flag to track whether any low mood entries were found
//        boolean lowMoodFound = false;
//
//        // Check each mood rating
//        for (int i = 0; i < moodRatings.size(); i++) {
//
//            // If mood is low, record the date and mood
//            if (moodRatings.get(i) <= 3.0) {
//                result.append("Low mood detected on ")
//                        .append(dates.get(i))
//                        .append(" (Mood: ")
//                        .append(moodRatings.get(i))
//                        .append(")\n");
//
//                // Set flag to true since at least one low mood was found
//                lowMoodFound = true;
//            }
//        }
//
//        // If no low moods were found, return a positive message
//        if (!lowMoodFound) {
//            return "No low moods detected. Keep up the good habits!";
//        }
//
//        // If low moods were found, append recommended coping strategies
//        result.append("Recommended coping strategies:\n")
//                .append("Talk to a friend or family member\n")
//                .append("Take a walk or do light exercise\n")
//                .append("Practice deep breathing or meditation\n")
//                .append("Write in your journal about your feelings\n")
//                .append("Get enough sleep and eat regularly\n");
//
//        // Return the result
//        return result.toString();
//    }
