package ca.ucalgary.lsandhu.projectgui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 11 April 2026
 * @Tutorial: T08
 *<p>
 * Controller for the Add Journal Reflection second window.
 * Handles user input for adding a new journal reflection entry.
 * This window is opened from the main window when button 2 is clicked.
 */
public class AddReflectionController {

    // The date text field in the second window
    @FXML private TextField reflectionDateInput;

    // The reflection text field in the second window
    @FXML private TextField reflectionTextInput;

    // The status label at the bottom of the second window
    @FXML private Label statusLabel;

    // The shared journal object passed in from the main window
    private MoodJournal journal;

    /**
     * Sets the journal so this controller can save entries to the same journal
     * that the main window is using.
     * This is called from HelloController right after the window opens.
     *
     * @param journal The MoodJournal instance from the main window.
     */
    public void setJournal(MoodJournal journal) {
        // Store the journal reference so handleSubmit can use it
        this.journal = journal;
    }

    /**
     * Validates the input fields and saves a new journal reflection entry.
     * Shows an error message in the status label if any field is empty.
     * Shows a confirmation message if the entry was saved successfully.
     * This is triggered when the user clicks the Submit button.
     */
    @FXML
    protected void handleSubmit() {

        // Read what the user typed in each field and remove any extra spaces
        String date = reflectionDateInput.getText().trim();
        String text = reflectionTextInput.getText().trim();

        // If either field is empty, show an error message and do not save
        if (date.isEmpty() || text.isEmpty()) {
            statusLabel.setText("Please fill out both the date and the reflection.");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Create a new JournalReflectionEntry object with the date and text
        JournalReflectionEntry entry = new JournalReflectionEntry(date, text);

        // Save the entry to the shared journal
        journal.addJournalReflection(entry);

        // Show a confirmation message in green
        statusLabel.setText("Reflection added for " + date + "!");
        statusLabel.setStyle("-fx-text-fill: green;");

        // Clear the fields so the user can add another entry if they want
        reflectionDateInput.clear();
        reflectionTextInput.clear();
    }

    /**
     * Closes the second window without saving anything.
     * This is triggered when the user clicks the Cancel button.
     */
    @FXML
    protected void handleCancel() {

        // Get the current stage (this second window) and close it
        Stage stage = (Stage) reflectionDateInput.getScene().getWindow();
        stage.close();
    }

}