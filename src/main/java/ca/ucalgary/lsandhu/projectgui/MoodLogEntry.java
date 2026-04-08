package ca.ucalgary.lsandhu.projectgui;

import java.util.ArrayList;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Represents a mood log entry in the journal.
 * Stores the date, a mood rating, and a list of emotions.
 */
public class MoodLogEntry extends JournalEntry {

    // Mood rating on a scale (1.0 to 10.0)
    private final double moodRating;

    // List of emotions associated with this mood entry
    private final ArrayList<Emotion> emotions;

    /**
     * Constructs a new MoodLogEntry with the given date, mood rating, and emotions.
     *
     * @param date       The date of the entry ("YYYY-MM-DD")
     * @param moodRating The mood rating for this entry
     * @param emotions   The list of emotions associated with this entry
     */
    public MoodLogEntry(String date, double moodRating, ArrayList<Emotion> emotions) {
        super(date); // Call constructor of JournalEntry to set the date
        this.moodRating = moodRating;
        this.emotions = emotions;
    }

    /**
     * Returns the mood rating of this entry.
     *
     * @return mood rating as a double
     */
    public double getMoodRating() {
        return moodRating;
    }

    /**
     * Returns the list of emotions recorded for this entry.
     *
     * @return ArrayList of Emotion
     */
    public ArrayList<Emotion> getEmotions() {
        return emotions;
    }


    /**
     * Checks whether this MoodLogEntry is equal to another object.
     *
     * @param obj the object to compare with
     * @return true if obj is a MoodLogEntry with the same date, mood rating, and emotions
     */
    @Override
    public boolean equals(Object obj) {

        // Check if the two references point to the same object
        if (this == obj) return true;

        // Check if the other object is a MoodLogEntry
        if (!(obj instanceof MoodLogEntry other)) return false;

        // Compare the date, mood rating, and emotions list for equality
        return date.equals(other.date) &&
                moodRating == other.moodRating &&
                emotions.equals(other.emotions);
    }

    /**
     * Returns a formatted string representation of the mood log entry.
     *
     * @return String showing date, mood rating, and emotions
     */
    @Override
    public String displayEntry() {
        return "[Mood Log] " + date + " | Mood: " + moodRating + " | Emotions: " + emotions;
    }
}