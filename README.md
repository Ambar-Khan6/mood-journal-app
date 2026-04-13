📓 Mood Journal — JavaFX Application
CPSC 233 | Tutorial T08 | University of Calgary
Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
Date: April 11, 2026

Table of Contents

Project Overview
Features
Project Structure
Class Descriptions
How to Run
How to Use
CSV Save & Load
Design Decisions
Known Limitations
Authors & Contact


Project Overview
Mood Journal is a JavaFX desktop application that allows users to track their daily mood and write personal journal reflections. Users can log mood ratings, select emotions, view trends and statistics, and save or load their data using CSV files.
The application uses object-oriented principles including inheritance, abstract classes, interfaces (Comparable), enums, ArrayLists, and HashMaps. It also features a multi-window GUI built with JavaFX and FXML.

Features
#FeatureDescription1Add Mood LogLog a date, mood rating (1.0–10.0), and an emotion2Add Journal ReflectionOpens a second window to write a dated reflection3View All EntriesDisplays all entries sorted by date4View by DateSearch entries using a specific date (YYYY-MM-DD)5View Mood LogsShows only mood log entries6View ReflectionsShows only journal reflection entries7Average Mood (Week)Calculates average mood over the last 7 entries8Average Mood (Month)Calculates average mood over all entries9Most Frequent EmotionsIdentifies which emotions appear most often10Best & Worst DaysHighlights the highest and lowest mood days11Mood TrendStates whether mood is improving or declining12Mood StreaksFinds longest positive and negative mood streaks13Predict Next MoodPredicts next mood based on recent trends14Coping StrategiesRecommends strategies for detected low moods15Save to CSVSaves all journal data to a .csv file16Load from CSVLoads journal data from an existing .csv file

Project Structure
projectgui/
│
├── Main.java                    # JavaFX application entry point
├── Launcher.java                # Alternative launcher for packaged JARs
│
├── HelloController.java         # Main window controller (all menu actions)
├── AddReflectionController.java # Second window controller (add reflection)
│
├── hello-view.fxml              # FXML layout for the main window
├── add-reflection-view.fxml     # FXML layout for the reflection window
│
├── MoodJournal.java             # Core data model (stores all entries)
├── JournalEntry.java            # Abstract base class for all entries
├── MoodLogEntry.java            # Subclass for mood log entries
├── JournalReflectionEntry.java  # Subclass for journal reflection entries
│
├── Emotion.java                 # Enum for emotion types
├── FileHandler.java             # Handles CSV save and load
└── Menu.java                    # Static utility methods for analytics

Class Descriptions
JournalEntry (Abstract)
The base class for all journal entries. Stores a date string and implements Comparable<JournalEntry> so entries can be sorted chronologically using Collections.sort(). Defines the abstract method displayEntry().
MoodLogEntry (extends JournalEntry)
Stores a mood rating (double) and a list of Emotion values. Overrides equals() to prevent duplicate entries on the same date with the same data.
JournalReflectionEntry (extends JournalEntry)
Stores a written reflection as a String. Opened from a separate GUI window.
Emotion (Enum)
Defines the six valid emotions: HAPPY, SAD, ANXIOUS, EXCITED, ANGRY, CALM.
MoodJournal
The main data model. Stores entries in both an ArrayList<JournalEntry> (for ordered access) and a HashMap<String, ArrayList<JournalEntry>> (for fast date-based lookup). Contains all analysis methods (averageMoodWeek, moodTrend, predictNextMood, etc.).
HelloController
Controls the main application window. Handles all button clicks, switches between the input and results views, and manages navigation to the second window.
AddReflectionController
Controls the second window for adding reflections. Receives the shared MoodJournal instance from HelloController via setJournal() so all entries are stored in the same journal.
FileHandler
Static utility class. saveToCSV() writes all entries to a comma-separated file. loadFromCSV() reads them back and reconstructs all entry objects. Commas inside reflection text are escaped as semicolons during save, and restored on load.
Menu
Static utility class containing all analytics logic (getMostFrequentEmotion, longestMoodStreaks, recommendCopingStrategies, etc.). Also contains a start() method for the original terminal-based menu interface.
Main / Launcher
Main extends Application and launches the JavaFX stage. It also checks for a command-line argument (a CSV filename) and auto-loads data on startup. Launcher is an alternative entry point used when packaging as a JAR.

How to Run
Requirements

Java 17 or higher
JavaFX 17 or higher (must be on the module path)
IntelliJ IDEA (recommended) or any Java IDE with JavaFX support

Running in IntelliJ IDEA

Clone or download the project.
Open the project in IntelliJ IDEA.
Ensure JavaFX is configured in your project's module settings.
Add the following VM options under Run > Edit Configurations:

   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml

Run Launcher.java (or Main.java) as the main class.

Running with a Pre-loaded CSV File
You can pass a CSV filename as a command-line argument to auto-load data on startup:
java -jar MoodJournal.jar journal.csv

How to Use
Adding a Mood Log

Click "1. Add Mood Log" in the left menu (or the app opens to this view by default).
Enter a date in YYYY-MM-DD format.
Enter a mood rating between 1.0 and 10.0.
Select an emotion from the dropdown.
Click Submit.


⚠️ All three fields must be filled. Duplicate entries for the same date are rejected.

Adding a Journal Reflection

Click "2. Add Reflection" in the left menu.
A second window opens. Enter the date and your reflection text.
Click Submit to save, or Cancel to close without saving.

Searching Entries by Date

Type a date (e.g., 2026-03-15) into the "Search by date" field at the top of the main panel.
Click "Search Entries by Date" to display all entries logged on that date.

Viewing Analytics

Click any of buttons 7–14 in the left menu to view statistics, trends, streaks, predictions, or coping recommendations.
Results appear in the main panel on the right.


CSV Save & Load
Saving

Click File > Save to CSV in the top menu bar.
Enter a filename (e.g., journal.csv) when prompted.
The file is saved in the project's working directory.

Loading

Click File > Load from CSV.
Enter the filename of the file you want to load.
All entries are added to the current journal session.

CSV Format
Each line in the CSV represents one entry:
Mood Log:
MOOD,2026-03-15,7.5,HAPPY
Journal Reflection:
REFLECTION,2026-03-16,Today was a productive day

ℹ️ Commas within reflection text are replaced with semicolons during save and restored on load.


Design Decisions

Two-panel layout: The input form and results area share the same center panel and toggle visibility. This avoids opening multiple windows for every action and keeps navigation clean.
Second window for reflections: The reflection form opens as a separate Stage to demonstrate multi-window JavaFX usage, and shares the same MoodJournal instance through setJournal().
HashMap for date lookup: getEntriesByDate() uses a HashMap<String, ArrayList<JournalEntry>> for O(1) date-based lookups, rather than iterating the full list.
Comparable for sorting: JournalEntry implements Comparable<JournalEntry> so Collections.sort() can sort entries chronologically without a custom comparator.
Static Menu methods: Analytics methods in Menu.java are static so they can be reused in both the original terminal interface and the GUI controller without creating a new Menu object.
CSV escaping: Commas in reflection text are replaced with semicolons on save to avoid breaking the CSV parser on load.


Known Limitations

The application does not validate that dates are real calendar dates (e.g., 9999-99-99 would be accepted).
Only one emotion can be selected per mood log entry in the GUI (the terminal version supports multiple).
CSV files must be in the application's working directory unless a full file path is provided.
The mood prediction algorithm is based on a simple average of recent entries and does not use a machine learning model.


Authors & Contact
NameEmailLekha Sandhulekha.sandhu@ucalgary.caSahaj Kaursahaj.kaur1@ucalgary.caAmbar Khanambar.khan@ucalgary.ca
Course: CPSC 233 — Introduction to Computer Science for Majors II
Tutorial: T08
University of Calgary