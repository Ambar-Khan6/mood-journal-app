package ca.ucalgary.lsandhu.projectgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class HelloController {
    @FXML private VBox entriesContainer;
    @FXML private Label statusBar;
    @FXML private TextField dateInput;
    @FXML private TextField moodInput;
    @FXML private ComboBox<Emotion> emotionComboBox;

    private MoodJournal journal = new MoodJournal();

    @FXML
    public void initialize() {
        emotionComboBox.getItems().setAll(Emotion.values());
    }

    @FXML
    protected void handleAddMoodLog() {
        try {
            String date = dateInput.getText();
            double rating = Double.parseDouble(moodInput.getText());
            Emotion selectedEmotion = emotionComboBox.getValue();

            if (selectedEmotion == null) {
                statusBar.setText("Please select an emotion.");
                return;
            }

            ArrayList<Emotion> emotions = new ArrayList<>();
            emotions.add(selectedEmotion);

            MoodLogEntry entry = new MoodLogEntry(date, rating, emotions);

            if (journal.addMoodLog(entry)) {
                statusBar.setText("Mood log added for " + date);
                clearInputs();
                handleViewMoodLogs();
            } else {
                statusBar.setText("Duplicate entry for this date.");
            }
        } catch (NumberFormatException e) {
            statusBar.setText("Invalid rating. Use a number (1.0 - 10.0)");
        }
    }

    @FXML
    protected void handleViewMoodLogs() {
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
    }

    public void handleCopingStrategies(ActionEvent actionEvent) {
    }
}
