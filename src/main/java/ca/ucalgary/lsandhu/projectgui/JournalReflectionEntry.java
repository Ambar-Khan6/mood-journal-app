package ca.ucalgary.lsandhu.projectgui;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Represents a journal entry that contains a written reflection.
 * Extends JournalEntry and stores the reflection text.
 */
public class JournalReflectionEntry extends JournalEntry {

    // The text of the user's journal reflection
    private final String reflectionText;

    /**
     * Constructs a new JournalReflectionEntry with the given date and reflection text.
     *
     * @param date           The date of the entry ("YYYY-MM-DD")
     * @param reflectionText The text content of the reflection
     */
    public JournalReflectionEntry(String date, String reflectionText) {
        super(date); // Set the date using the superclass constructor
        this.reflectionText = reflectionText;
    }

    /**
     * Returns the reflection text of this journal entry.
     *
     * @return the reflection text as a String
     */
    public String getReflectionText() {
        return reflectionText;
    }

    /**
     * Returns a formatted string representing the journal reflection entry.
     *
     * @return formatted string showing the date and reflection
     */
    @Override
    public String displayEntry() {
        return "[Reflection] " + date + " | " + reflectionText;
    }
}