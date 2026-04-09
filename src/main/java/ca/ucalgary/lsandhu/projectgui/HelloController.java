package ca.ucalgary.lsandhu.projectgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Optional;

public class HelloController {
    @FXML private VBox inputArea;
    @FXML private VBox resultsArea;
    @FXML private Label resultsHeader;
    @FXML private VBox entriesContainer;
    @FXML private Label statusBar;
    @FXML private TextField dateInput;
    @FXML private TextField moodInput;
    @FXML private ComboBox<Emotion> emotionComboBox;

    private MoodJournal journal = new MoodJournal();

    @FXML
    public void initialize() {
        emotionComboBox.getItems().setAll(Emotion.values());
        showInputView();
    }

    private void showInputView() {
        inputArea.setVisible(true);
        inputArea.setManaged(true);
        resultsArea.setVisible(false);
        resultsArea.setManaged(false);
    }

    private void showResultsView(String headerText) {
        inputArea.setVisible(false);
        inputArea.setManaged(false);
        resultsArea.setVisible(true);
        resultsArea.setManaged(true);
        resultsHeader.setText(headerText);
    }

    @FXML
    protected void handleNavToAddMood() {
        showInputView();
        statusBar.setText("Enter mood details below.");
    }

    @FXML
    protected void handleAddMoodLog() {
        showInputView();

        String date = dateInput.getText();
        Emotion selectedEmotion = emotionComboBox.getValue();

        if (date.isEmpty() || moodInput.getText().isEmpty() || selectedEmotion == null) {
            showAlert("Input Error", "Missing Information",
                    "Please fill out the date, rating, and emotion.");
            return;
        }

        try {
            double rating = Double.parseDouble(moodInput.getText());

            ArrayList<Emotion> emotions = new ArrayList<>();
            emotions.add(selectedEmotion);

            MoodLogEntry entry = new MoodLogEntry(date, rating, emotions);

            if (journal.addMoodLog(entry)) {
                statusBar.setText("Mood log added for " + date);
                clearInputs();
            } else {
                statusBar.setText("Duplicate entry for this date.");
            }
        } catch (NumberFormatException e) {
            statusBar.setText("Invalid rating. Use a number (1.0 - 10.0)");
        }
    }

    @FXML
    protected void handleViewMoodLogs() {
        showResultsView("Previous Mood Logs");

        entriesContainer.getChildren().clear();
        ArrayList<JournalEntry> entries = journal.getAllEntries();

        if (entries.isEmpty()) {
            statusBar.setText("No entries to display.");
            return;
        }

        for (JournalEntry entry : entries) {
            if (entry instanceof MoodLogEntry) {
                Label label = new Label(entry.displayEntry());
                label.setStyle("-fx-padding: 10; -fx-border-color: #eee; -fx-border-width: 0 0 1 0;");
                entriesContainer.getChildren().add(label);
            }
        }
        statusBar.setText("Showing all mood logs.");
    }

    private void clearInputs() {
        dateInput.clear();
        moodInput.clear();
        if (emotionComboBox != null) {
            emotionComboBox.getSelectionModel().clearSelection();
        }
    }

    public void handleFrequentEmotions(ActionEvent actionEvent) {
        showResultsView("Most Frequent Emotions");
        entriesContainer.getChildren().clear();
        String result = Menu.getMostFrequentEmotion(journal);
        displayInResults(result);
        statusBar.setText("Showing most frequent emotion(s).");
    }

    public void handleCopingStrategies(ActionEvent actionEvent) {
        showResultsView("Recommended Coping Strategies");
        entriesContainer.getChildren().clear();
        String result = Menu.recommendCopingStrategies(journal);
        displayInResults(result);
        statusBar.setText("Showing recommended coping strategies.");
    }

    private void displayInResults(String text) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle("-fx-padding: 10; -fx-border-color: #ddd; -fx-border-width: 0 0 1 0; -fx-font-size: 14;");
        entriesContainer.getChildren().add(label);
    }

    @FXML
    public void handleSaveToCSV(ActionEvent actionEvent) {
        TextInputDialog dialog = new TextInputDialog("journal.csv");
        dialog.setTitle("Save to CSV");
        dialog.setHeaderText("Save your Mood Journal");
        dialog.setContentText("Please enter the file name:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(fileName -> {
            FileHandler.saveToCSV(journal, fileName);
            statusBar.setText("Journal saved to " + fileName);
        });
    }

    @FXML
    public void handleLoadFromCSV(ActionEvent actionEvent) {
        TextInputDialog dialog = new TextInputDialog("journal.csv");
        dialog.setTitle("Load from CSV");
        dialog.setHeaderText("Load a Mood Journal");
        dialog.setContentText("Please enter the file name to load:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(fileName -> {
            try {
                FileHandler.loadFromCSV(journal, fileName);
                statusBar.setText("Successfully loaded " + fileName);

                showInputView();
            } catch (Exception e) {
                statusBar.setText("Error: Could not load file. Make sure it exists.");
            }
        });
    }

    public MoodJournal getJournal() {
        return this.journal;
    }

    public void setStatusBarText(String message) {
        if (statusBar != null) {
            statusBar.setText(message);
        }
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
