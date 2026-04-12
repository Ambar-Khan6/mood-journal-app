package ca.ucalgary.lsandhu.projectgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;


/**
 * Controller for the Mood Journal GUI.
 */
public class HelloController {

    @FXML private VBox inputArea; // The area where you type new logs
    @FXML private VBox resultsArea; // The area where logs/analysis are shown
    @FXML private Label resultsHeader; // The title for the results section
    @FXML private VBox entriesContainer; // The list where entries are added
    @FXML private Label statusBar; // The text bar at the very bottom
    @FXML private TextField dateInput; // Date text box
    @FXML private TextField moodInput; // Rating text box
    @FXML private ComboBox<Emotion> emotionComboBox; // Emotion dropdown
    @FXML private VBox reflectionInputArea; // The area where you type reflections
    @FXML private TextField reflectionDateInput; // Date field for reflections
    @FXML private TextField reflectionTextInput; // Text field for reflection content
    @FXML private TextField searchDateInput; // Date field for searching entries by date

    // The object that stores all our logs
    private MoodJournal journal = new MoodJournal();

    /**
     * Sets up the app when it first opens.
     */
    @FXML
    public void initialize() {

        // Put all emotions into the dropdown menu
        emotionComboBox.getItems().setAll(Emotion.values());

        // Start by showing the input form
        showInputView();
    }

    /**
     * Shows the input form and hides the results list.
     */
    private void showInputView() {
        inputArea.setVisible(true);
        inputArea.setManaged(true);
        resultsArea.setVisible(false);
        resultsArea.setManaged(false);
    }

    /**
     * Shows the results list and hides the input form.
     * @param headerText The title to show at the top of the results.
     */
    private void showResultsView(String headerText) {
        inputArea.setVisible(false);
        inputArea.setManaged(false);
        resultsArea.setVisible(true);
        resultsArea.setManaged(true);
        resultsHeader.setText(headerText);
    }

    /**
     * Goes back to the 'Add Mood Log' screen.
     */
    @FXML
    protected void handleNavToAddMood() {
        showInputView();
        // Hide the reflection input area when going back to mood log
        reflectionInputArea.setVisible(false);
        reflectionInputArea.setManaged(false);
        statusBar.setText("Enter mood details below.");
    }


    /**
     * Validates and saves a new mood log.
     */
    @FXML
    protected void handleAddMoodLog() {

        // Switch the screen view to show the input form
        showInputView();

        String date = dateInput.getText();
        Emotion selectedEmotion = emotionComboBox.getValue();

        // Stop here and let user know if anything is left blank
        if (date.isEmpty() || moodInput.getText().isEmpty() || selectedEmotion == null) {
            showAlert("Input Error", "Missing Information",
                    "Please fill out the date, rating, and emotion.");
            return;
        }

        try {

            // Turn the rating text into a number
            double rating = Double.parseDouble(moodInput.getText());

            // Create the entry object
            ArrayList<Emotion> emotions = new ArrayList<>();
            emotions.add(selectedEmotion);
            MoodLogEntry entry = new MoodLogEntry(date, rating, emotions);

            // Add to the journal and check for duplicate dates
            if (journal.addMoodLog(entry)) {
                statusBar.setText("Mood log added for " + date);
                clearInputs(); // Wipe boxes for next entry
            } else {
                statusBar.setText("Duplicate entry for this date.");
            }
        } catch (NumberFormatException e) {
            // If the user typed something instead of a number
            statusBar.setText("Invalid rating. Use a number (1.0 - 10.0)");
        }
    }

    /**
     * Shows all the logs we have saved so far.
     */
    @FXML
    protected void handleViewMoodLogs() {

        // Switch the screen view to show the results list
        showResultsView("Previous Mood Logs");

        entriesContainer.getChildren().clear(); // Clear old list from screen

        // Get the list of every entry currently stored in the journal
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        // Stop here and let user know if nothing is saved yet
        if (entries.isEmpty()) {
            statusBar.setText("No entries to display.");
            return;
        }

        // Loop through every entry we found in the journal
        for (JournalEntry entry : entries) {

            // Display if it is a Mood Log
            if (entry instanceof MoodLogEntry) {
                Label label = new Label(entry.displayEntry());
                label.setStyle("-fx-padding: 10; -fx-border-color: #eee; -fx-border-width: 0 0 1 0;");
                entriesContainer.getChildren().add(label);
            }
        }
        statusBar.setText("Showing all mood logs.");
    }

    /**
     * Resets the input fields so the user can type a fresh entry.
     */
    private void clearInputs() {
        dateInput.clear(); // Clears the date box
        moodInput.clear(); // Clears the rating box
        if (emotionComboBox != null) {

            // Unselects whatever emotion was chosen in the dropdown
            emotionComboBox.getSelectionModel().clearSelection();
        }
    }

    /**
     * Shows which emotions appear most often in the journal.
     */
    public void handleFrequentEmotions(ActionEvent actionEvent) {

        // Switch the screen view to show the results list
        showResultsView("Most Frequent Emotions");

        // Clear out any old text on the screen
        entriesContainer.getChildren().clear();

        // Ask the Menu class to calculate the stats
        String result = Menu.getMostFrequentEmotion(journal);

        // Show calculation on the screen
        displayInResults(result);
        statusBar.setText("Showing most frequent emotion(s).");
    }

    /**
     * Shows helpful coping strategies based on the users mood history.
     */
    public void handleCopingStrategies(ActionEvent actionEvent) {

        // Switch the screen view to show the results list
        showResultsView("Recommended Coping Strategies");

        // Clear out any old text on the screen
        entriesContainer.getChildren().clear();

        // Get the recommendations from the Menu class
        String result = Menu.recommendCopingStrategies(journal);

        // Show the tips on the screen
        displayInResults(result);
        statusBar.setText("Showing recommended coping strategies.");
    }

    /**
     * Helper to format and add text to the results area.
     * @param text The string to display.
     */
    private void displayInResults(String text) {
        Label label = new Label(text);
        label.setWrapText(true); // Makes sure long sentences wrap to the next line

        // Adds padding and a border so it looks organized
        label.setStyle("-fx-padding: 10; -fx-border-color: #ddd; -fx-border-width: 0 0 1 0; -fx-font-size: 14;");
        entriesContainer.getChildren().add(label);
    }

    /**
     * Save all data into a file.
     */
    @FXML
    public void handleSaveToCSV(ActionEvent actionEvent) {

        // Create a popup box asking for a filename
        TextInputDialog dialog = new TextInputDialog("journal.csv");
        dialog.setTitle("Save to CSV");
        dialog.setHeaderText("Save your Mood Journal");
        dialog.setContentText("Please enter the file name:");

        // If the user clicks "OK", save the file
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(fileName -> {
            FileHandler.saveToCSV(journal, fileName);
            statusBar.setText("Journal saved to " + fileName);
        });
    }

    /**
     * Load data from a file.
     */
    @FXML
    public void handleLoadFromCSV(ActionEvent actionEvent) {

        // Create a popup box asking which file to open
        TextInputDialog dialog = new TextInputDialog("journal.csv");
        dialog.setTitle("Load from CSV");
        dialog.setHeaderText("Load a Mood Journal");
        dialog.setContentText("Please enter the file name to load:");

        // If the user clicks "OK", try to load the data
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(fileName -> {
            try {

                // Read the file and fill the journal object
                FileHandler.loadFromCSV(journal, fileName);
                statusBar.setText("Successfully loaded " + fileName);

                // Go back to the home page so the user can start adding logs
                showInputView();
            } catch (Exception e) {

                // If the file name was wrong or the file is missing
                statusBar.setText("Error: Could not load file. Make sure it exists.");
            }
        });
    }

    /**
     * Gives the Main class access to the journal.
     * @return The current journal data
     */
    public MoodJournal getJournal() {
        return this.journal;
    }

    /**
     * Allows other classes to change the text at the bottom of the screen.
     * @param message The text to show in the status bar.
     */
    public void setStatusBarText(String message) {
        if (statusBar != null) {
            statusBar.setText(message);
        }
    }

    /**
     * Helper to show a separate error window.
     * @param title   The text shown in the top bar of the window.
     * @param header  The main error heading.
     * @param content The explanation of the error.
     */
    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait(); // Waits for user to click 'OK'
    }

    /**
     * Handles the "Average Mood (Week)" button click.
     * Retrieves the average mood rating from the last 7 mood log entries
     * and displays the result in the results area.
     * If no mood logs exist, displays an appropriate message.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleAvgMoodWeek(ActionEvent actionEvent) {
        showResultsView("Average Mood (Week)");
        entriesContainer.getChildren().clear();
        double weekly = journal.averageMoodWeek();
        if (weekly == 0.0) displayInResults("No mood logs recorded.");
        else displayInResults("Weekly average mood: " + weekly);
        statusBar.setText("Showing weekly average mood.");
    }

    /**
     * Handles the "Average Mood (Month)" button click.
     * Retrieves the average mood rating across all recorded mood log entries
     * and displays the result in the results area.
     * If no mood logs exist, displays an appropriate message.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleAvgMoodMonth(ActionEvent actionEvent) {
        showResultsView("Average Mood (Month)");
        entriesContainer.getChildren().clear();
        double monthly = journal.averageMoodMonth();
        if (monthly == 0.0) displayInResults("No mood logs recorded.");
        else displayInResults("Monthly average mood: " + monthly);
        statusBar.setText("Showing monthly average mood.");
    }

    /**
     * Handles the "Best/Worst Days" button click.
     * Finds the mood log entry with the highest rating (best day)
     * and the entry with the lowest rating (worst day), then displays
     * both results in the results area.
     * If no mood logs exist, displays an appropriate message.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleBestWorstDays(ActionEvent actionEvent) {
        showResultsView("Best and Worst Mood Days");
        entriesContainer.getChildren().clear();
        displayInResults(journal.bestWorstMoodDays());
        statusBar.setText("Showing best and worst mood days.");
    }

    /**
     * Handles the "Mood Trend" button click.
     * Compares the two most recent mood log entries to determine
     * whether the user's mood is increasing, decreasing, or staying the same,
     * then displays the result in the results area.
     * If fewer than two mood logs exist, displays an appropriate message.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleMoodTrend(ActionEvent actionEvent) {
        showResultsView("Mood Trend");
        entriesContainer.getChildren().clear();
        displayInResults(journal.moodTrend());
        statusBar.setText("Showing mood trend.");
    }

    /**
     * Handles the "Predict Mood" button click.
     * Predicts the user's mood for the next day based on the weekly average
     * of the most recent mood log entries, then displays the prediction
     * in the results area.
     * If no mood logs exist, displays an appropriate message.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handlePredictMood(ActionEvent actionEvent) {
        showResultsView("Predict Next Mood");
        entriesContainer.getChildren().clear();
        double predicted = journal.predictNextMood();
        if (predicted == 0.0) displayInResults("Not enough data to predict.");
        else displayInResults("Predicted next mood: " + predicted);
        statusBar.setText("Showing predicted next mood.");
    }

     /**
     * Opens the Add Journal Reflection second window.
     * Passes the shared journal object to the new window's controller
     * so entries are saved to the same journal.
     * This is triggered when the user clicks button 2 in the menu.
     */
    @FXML
    protected void handleNavToAddReflection() {
        try {
            // Load the fxml file for the second window
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("add-reflection-view.fxml")
            );

            // Create the scene from the fxml
            javafx.scene.Parent root = loader.load();

            // Get the controller of the second window
            AddReflectionController controller = loader.getController();

            // Pass the journal to the second window so it saves to the same journal
            controller.setJournal(journal);

            // Create and configure the new stage (window)
            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setTitle("Add Journal Reflection");
            stage.setScene(new javafx.scene.Scene(root));

            // Show the second window
            stage.show();

            // Update status bar in the main window
            statusBar.setText("Add Reflection window opened.");

        } catch (Exception e) {
            // If the fxml file could not be loaded show an error
            statusBar.setText("Error opening Add Reflection window.");
        }
    }

    /**
     * Validates and saves a new journal reflection entry.
     * Shows a pop-up alert if the date or text fields are empty.
     * This is triggered when the user clicks Submit on the reflection form.
     */
    @FXML
    protected void handleAddReflection() {
        String date = reflectionDateInput.getText().trim();
        String text = reflectionTextInput.getText().trim();

        // Show a pop-up if any field is left empty
        if (date.isEmpty() || text.isEmpty()) {
            showAlert("Input Error", "Missing Information",
                    "Please fill out both the date and the reflection text.");
            return;
        }

        // Create the reflection entry object and add it to the journal
        JournalReflectionEntry entry = new JournalReflectionEntry(date, text);
        journal.addJournalReflection(entry);

        // Clear the fields for the next entry
        reflectionDateInput.clear();
        reflectionTextInput.clear();
        statusBar.setText("Journal reflection added for " + date);
    }

    /**
     * Shows all journal entries both mood logs and reflections, sorted by date.
     * Uses compareTo() from JournalEntry via Collections.sort().
     * This is triggered when the user clicks button 3 in the menu.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleViewAllEntries(ActionEvent actionEvent) {
        showResultsView("All Journal Entries");
        entriesContainer.getChildren().clear();

        // Get all entries from the journal
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        if (entries.isEmpty()) {
            displayInResults("No entries recorded.");
            statusBar.setText("No entries to display.");
            return;
        }

        // Sort all entries by date using compareTo() from JournalEntry
        Collections.sort(entries);

        // Loop through and display every entry
        for (JournalEntry entry : entries) {
            Label label = new Label(entry.displayEntry());
            label.setWrapText(true);
            label.setStyle("-fx-padding: 10; -fx-border-color: #eee; -fx-border-width: 0 0 1 0;");
            entriesContainer.getChildren().add(label);
        }
        statusBar.setText("Showing all entries sorted by date.");
    }

    /**
     * Shows all entries recorded on a specific date entered by the user.
     * Uses the entriesByDate HashMap for fast lookup.
     * Shows a pop-up alert if the date field is empty.
     * This is triggered when the user clicks the Search button on button 4.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleViewEntriesByDate(ActionEvent actionEvent) {
        showResultsView("Entries by Date");
        entriesContainer.getChildren().clear();

        String date = searchDateInput.getText().trim();

        // Show a pop-up if the date field is empty
        if (date.isEmpty()) {
            showAlert("Input Error", "Missing Date",
                    "Please enter a date to search (YYYY-MM-DD).");
            return;
        }

        // Look up entries for that date in the HashMap
        ArrayList<JournalEntry> entries = journal.getEntriesByDate().get(date);

        // If entries don't exist or is empty display this message
        if (entries == null || entries.isEmpty()) {
            displayInResults("No entries found for " + date);
            statusBar.setText("No entries found for " + date);
            return;
        }

        // Display every entry found for that date
        for (JournalEntry entry : entries) {
            Label label = new Label(entry.displayEntry());
            label.setWrapText(true);
            label.setStyle("-fx-padding: 10; -fx-border-color: #eee; -fx-border-width: 0 0 1 0;");
            entriesContainer.getChildren().add(label);
        }
        statusBar.setText("Showing entries for " + date);
    }


    /**
     * Shows only the journal reflection entries from the journal.
     * Skips mood log entries and only displays JournalReflectionEntry objects.
     * This is triggered when the user clicks button 6 in the menu.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleViewReflections(ActionEvent actionEvent) {
        showResultsView("Journal Reflections");
        entriesContainer.getChildren().clear();

        boolean found = false;

        // Loop through all entries and only show reflections
        for (JournalEntry entry : journal.getAllEntries()) {
            if (entry instanceof JournalReflectionEntry) {
                Label label = new Label(entry.displayEntry());
                label.setWrapText(true);
                label.setStyle("-fx-padding: 10; -fx-border-color: #eee; -fx-border-width: 0 0 1 0;");
                entriesContainer.getChildren().add(label);
                found = true;
            }
        }

        // If not found, display a message
        if (!found) {
            displayInResults("No journal reflections recorded.");
        }
        statusBar.setText("Showing journal reflections.");
    }


    /**
     * Finds and displays the longest positive and negative mood streaks.
     * A positive day is any day with a mood rating above 5.0.
     * A negative day is any day with a mood rating of 5.0 or lower.
     * This is triggered when the user clicks button 12 in the menu.
     *
     * @param actionEvent The button click event triggered by the user.
     */
    @FXML
    public void handleMoodStreaks(ActionEvent actionEvent) {
        showResultsView("Longest Mood Streaks");
        entriesContainer.getChildren().clear();

        // Call the existing longestMoodStreaks method from Menu
        String result = Menu.longestMoodStreaks(journal);
        displayInResults(result);
        statusBar.setText("Showing longest mood streaks.");
    }

    /**
     * Closes the application when the Exit button is clicked.
     */
    @FXML
    public void handleExit(ActionEvent actionEvent) {
        // Get the current window and close it
        javafx.stage.Stage stage = (javafx.stage.Stage) statusBar.getScene().getWindow();
        stage.close();
    }
}