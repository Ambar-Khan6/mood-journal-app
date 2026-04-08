package ca.ucalgary.lsandhu.projectgui;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Abstract base class for all types of journal entries.
 * Stores a date and defines common behavior for all entries.
 * Implements Comparable to allow sorting by date.
 */
public abstract class JournalEntry implements Comparable<JournalEntry> {

    // The date of this journal entry ("YYYY-MM-DD")
    protected String date;

    /**
     * Constructs a new journal entry with the specified date.
     *
     * @param date The date of the entry
     */
    public JournalEntry(String date) {
        this.date = date;
    }

    /**
     * Returns the date of the entry.
     *
     * @return the entry's date as a String
     */
    public String getDate() {
        return date;
    }

    /**
     * Abstract method that must be implemented by subclasses to display the entry's content in a readable format.
     *
     * @return a formatted string representing the entry
     */
    public abstract String displayEntry();

    /**
     * Compares this journal entry to another based on date.
     *
     * @param other the other JournalEntry to compare to
     * @return negative if this date is before other, positive if after, zero if equal
     */
    @Override
    public int compareTo(JournalEntry other) {
        return this.date.compareTo(other.date);
    }

    /**
     * Returns a string representation of the entry.
     *
     * @return a string representing the entry
     */
    @Override
    public String toString() {
        return displayEntry();
    }
}