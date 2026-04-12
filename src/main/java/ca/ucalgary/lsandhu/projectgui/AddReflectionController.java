package ca.ucalgary.lsandhu.projectgui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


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

}