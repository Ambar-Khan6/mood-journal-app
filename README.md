#  Mood Journal GUI

##  Project Overview

The **Mood Journal GUI** is a JavaFX-based desktop application designed to help users record, manage, and analyze their emotional well-being over time. This project extends a previously developed backend mood journal system by integrating a fully interactive graphical user interface (GUI).

The application enables users to log daily moods, write reflections, and generate meaningful insights such as mood trends, averages, and emotional patterns.

Developed as part of **CPSC 233**, this project demonstrates concepts in **object-oriented programming, GUI development, file I/O, and data analysis**.

---

##  Authors

* Lekha Sandhu
* Sahaj Kaur
* Ambar Khan

**Course:** CPSC 233
**Tutorial Section:** T08
**Date:** April 11, 2026

---

##  System Architecture

The application follows a **Model-View-Controller (MVC)** design pattern:

* **Model**

  * `MoodJournal`
  * `JournalEntry`, `MoodLogEntry`, `JournalReflectionEntry`
  * Handles all data storage, processing, and analysis

* **View**

  * `hello-view.fxml`
  * Defines the GUI layout using JavaFX FXML

* **Controller**

  * `HelloController`
  * Manages user interactions and connects the GUI with the backend logic

* **Utility Classes**

  * `FileHandler` → Handles CSV persistence
  * `Menu` → Provides analysis and recommendation logic

This separation ensures **modularity, maintainability, and scalability**.

---

##  Core Features

###  Mood Logging

* Users can create mood entries with:

  * Date (`YYYY-MM-DD`)
  * Mood rating (1.0–10.0)
  * Selected emotion
* Duplicate entries for the same date are prevented
* Input validation ensures correct data entry

---

###  Journal Reflections

* Users can write detailed reflections in a separate window
* Reflection entries are stored alongside mood logs
* Supports multiple entries per date

---

### Data Analysis & Insights

The system provides real-time emotional analytics:

* **Average Mood (Week)**
  Calculates the average of the most recent 7 mood entries

* **Average Mood (Month)**
  Computes the average across all mood entries

* **Mood Trend Detection**
  Identifies whether mood is increasing, decreasing, or stable

* **Best and Worst Days**
  Determines highest and lowest mood ratings

* **Mood Prediction**
  Predicts future mood using recent averages

* **Mood Streaks**
  Tracks longest positive (>5.0) and negative (≤5.0) streaks

---

###  Emotional Intelligence Features

* **Most Frequent Emotions**
  Tracks and displays dominant emotional patterns

* **Coping Strategy Recommendations**
  Suggests actionable strategies based on low mood patterns

---

###  Data Retrieval & Filtering

* View all entries sorted chronologically
* Search entries by specific date using efficient lookup (HashMap)
* Filter views:

  * Mood logs only
  * Reflection entries only

---

###  File Persistence (CSV)

* Save journal data to a CSV file
* Load previously saved journal data
* Supports both:

  * Mood log entries
  * Reflection entries

Robust error handling ensures safe file operations.

---

##  User Interface Design

The GUI is implemented using **JavaFX with FXML**, providing a structured and responsive layout:

* **Navigation Sidebar**

  * Centralized access to all features

* **Input Panel**

  * Clean form for entering mood logs

* **Results Panel**

  * Dynamically updates based on selected functionality

* **Search Bar**

  * Quick lookup for entries by date

* **Status Bar**

  * Provides real-time feedback and system messages

* **Popup Dialogs**

  * Used for file input and error handling

---

##  How to Run the Application

###  Requirements

* Java JDK 17 or higher
* JavaFX SDK properly configured
* Maven (if using provided project structure)

---

### ▶ Running the Program

#### Option 1: Using IDE (Recommended)

1. Open the project in IntelliJ or Eclipse
2. Ensure JavaFX is configured
3. Run:

   ```
   Launcher.java
   ```

---

#### Option 2: Using Command Line

1. Compile the project
2. Run:

   ```
   java Main <optional_csv_file>
   ```

Example:

```
java Main journal.csv
```

This will automatically load saved data at startup.

---

##  Project Structure

```
projectgui/
│
├── Main.java                 # JavaFX application entry point
├── Launcher.java             # Program launcher
├── HelloController.java      # Main GUI controller
├── MoodJournal.java          # Core data model
├── FileHandler.java          # CSV read/write logic
├── Emotion.java              # Enum for emotions
├── JournalEntry.java         # Base class
├── MoodLogEntry.java         # Mood entry subclass
├── JournalReflectionEntry.java # Reflection subclass
│
├── hello-view.fxml           # Main GUI layout
├── add-reflection-view.fxml  # Reflection input window
```

---

##  Design Decisions

* **HashMap for Date Lookup**

  * Enables efficient retrieval of entries by date (O(1) average case)

* **ArrayList for Entry Storage**

  * Maintains insertion order and supports sequential analysis

* **Separation of Concerns**

  * GUI logic and business logic are clearly separated

* **Type-Based Entry Handling**

  * Uses polymorphism (`instanceof`) to distinguish entry types

---

##  Limitations

* Date format is not strictly validated beyond string input
* CSV format does not support complex text formatting
* Mood prediction uses a simple average (can be improved with advanced models)

---

##  Future Improvements

* Calendar-based date picker
* Graphical mood trends (charts)
* User authentication and profiles
* Cloud-based storage
* Enhanced prediction using machine learning

---

##  License

This project was developed for academic purposes as part of CPSC 233.
