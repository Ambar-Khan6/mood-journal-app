# Mood Journal — JavaFX Application

**CPSC 233 | Tutorial T08 | University of Calgary**
**Authors:** Lekha Sandhu, Sahaj Kaur, Ambar Khan
**Date:** April 11, 2026

---

## Table of Contents

1. Project Overview
2. Features
3. Project Structure
4. Class Descriptions
5. How to Run
6. How to Use
7. CSV Save & Load
8. Design Decisions
9. Known Limitations
10. Authors & Contact

---

## Project Overview

Mood Journal is a JavaFX desktop application that allows users to track their daily mood and write personal journal reflections. Users can log mood ratings, select emotions, view trends and statistics, and save or load their data using CSV files.

The application uses object-oriented principles including inheritance, abstract classes, interfaces (`Comparable`), enums, `ArrayList`, and `HashMap`. It also features a multi-window GUI built with JavaFX and FXML.

---

## Features

| #  | Feature                | Description                                        |
| -- | ---------------------- | -------------------------------------------------- |
| 1  | Add Mood Log           | Log a date, mood rating (1.0–10.0), and an emotion |
| 2  | Add Journal Reflection | Opens a second window to write a dated reflection  |
| 3  | View All Entries       | Displays all entries sorted by date                |
| 4  | View by Date           | Search entries using a specific date (YYYY-MM-DD)  |
| 5  | View Mood Logs         | Shows only mood log entries                        |
| 6  | View Reflections       | Shows only journal reflection entries              |
| 7  | Average Mood (Week)    | Calculates average mood over the last 7 entries    |
| 8  | Average Mood (Month)   | Calculates average mood over all entries           |
| 9  | Most Frequent Emotions | Identifies which emotions appear most often        |
| 10 | Best & Worst Days      | Highlights the highest and lowest mood days        |
| 11 | Mood Trend             | States whether mood is improving or declining      |
| 12 | Mood Streaks           | Finds longest positive and negative mood streaks   |
| 13 | Predict Next Mood      | Predicts next mood based on recent trends          |
| 14 | Coping Strategies      | Recommends strategies for detected low moods       |
| 15 | Save to CSV            | Saves all journal data to a `.csv` file            |
| 16 | Load from CSV          | Loads journal data from an existing `.csv` file    |

---

## Project Structure

```
projectgui/
│
├── Main.java
├── Launcher.java
│
├── HelloController.java
├── AddReflectionController.java
│
├── hello-view.fxml
├── add-reflection-view.fxml
│
├── MoodJournal.java
├── JournalEntry.java
├── MoodLogEntry.java
├── JournalReflectionEntry.java
│
├── Emotion.java
├── FileHandler.java
└── Menu.java
```

---

## Class Descriptions

### JournalEntry (Abstract)

The base class for all journal entries. Stores a date string and implements `Comparable<JournalEntry>` so entries can be sorted chronologically using `Collections.sort()`. Defines the abstract method `displayEntry()`.

### MoodLogEntry

Extends `JournalEntry`. Stores a mood rating (`double`) and a list of `Emotion` values. Overrides `equals()` to prevent duplicate entries.

### JournalReflectionEntry

Extends `JournalEntry`. Stores a reflection as a `String`. Created through a separate GUI window.

### Emotion (Enum)

Defines valid emotions: `HAPPY`, `SAD`, `ANXIOUS`, `EXCITED`, `ANGRY`, `CALM`.

### MoodJournal

Core data model. Uses:

* `ArrayList<JournalEntry>` for ordered storage
* `HashMap<String, ArrayList<JournalEntry>>` for fast date lookup

Contains all analysis methods such as averages, trends, and predictions.

### HelloController

Main GUI controller. Handles all user interactions, navigation, and display logic.

### AddReflectionController

Controls the second window. Shares the same `MoodJournal` instance via `setJournal()`.

### FileHandler

Handles CSV persistence.

* `saveToCSV()` writes data
* `loadFromCSV()` reconstructs entries

### Menu

Static utility class containing analytics logic (e.g., streaks, coping strategies).

### Main / Launcher

* `Main`: Launches JavaFX application and optionally loads CSV
* `Launcher`: Alternate entry point for running the application

---

## How to Run

### Requirements

* Java 17 or higher
* JavaFX 17 or higher
* IntelliJ IDEA (recommended)

---

### Running in IntelliJ IDEA

1. Open the project
2. Configure JavaFX in project settings
3. Add VM options:

```
--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
```

4. Run `Launcher.java` or `Main.java`

---

### Running with a CSV File

```
java -jar MoodJournal.jar journal.csv
```

---

## How to Use

### Adding a Mood Log

1. Click "Add Mood Log"
2. Enter date (YYYY-MM-DD)
3. Enter rating (1.0–10.0)
4. Select emotion
5. Click Submit

---

### Adding a Reflection

1. Click "Add Reflection"
2. Enter date and text
3. Submit or cancel

---

### Searching by Date

1. Enter date in search field
2. Click search button

---

### Viewing Analytics

Use menu options to display:

* Averages
* Trends
* Streaks
* Predictions
* Coping strategies

---

## CSV Save & Load

### Saving

* File → Save to CSV
* Enter filename

### Loading

* File → Load from CSV
* Enter filename

---

### CSV Format

**Mood Log:**

```
MOOD,2026-03-15,7.5,HAPPY
```

**Reflection:**

```
REFLECTION,2026-03-16,Today was a productive day
```

Commas in reflections are replaced with semicolons during saving.

---

## Design Decisions

* Two-panel layout improves usability and avoids excessive windows
* Separate reflection window demonstrates multi-stage JavaFX design
* HashMap enables efficient date lookup
* Comparable allows clean sorting without custom comparators
* Static Menu methods improve reuse across GUI and terminal versions
* CSV escaping prevents parsing errors

---

## Known Limitations

* Date format is not strictly validated
* Only one emotion per mood entry in GUI
* CSV must be in working directory unless full path is provided
* Mood prediction uses simple averaging

---

## Authors & Contact

| Name         | Email                                                       |
| ------------ | ----------------------------------------------------------- |
| Lekha Sandhu | [lekha.sandhu@ucalgary.ca](mailto:lekha.sandhu@ucalgary.ca) |
| Sahaj Kaur   | [sahaj.kaur1@ucalgary.ca](mailto:sahaj.kaur1@ucalgary.ca)   |
| Ambar Khan   | [ambar.khan@ucalgary.ca](mailto:ambar.khan@ucalgary.ca)     |

**Course:** CPSC 233 — Introduction to Computer Science for Majors II
**Tutorial:** T08
**University:** University of Calgary

---
