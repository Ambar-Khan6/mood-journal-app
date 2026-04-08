package ca.ucalgary.lsandhu.projectgui;

import java.util.ArrayList;

/**
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 22 March 2026
 * @Tutorial: T08
 * <p>
 * Represents the possible emotions that can be recorded in a MoodLogEntry.
 */
public enum Emotion {
    HAPPY, SAD, ANXIOUS, EXCITED, ANGRY, CALM;

    /**
     * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
     * @Date: 22 March 2026
     * @Tutorial: T08
     * <p>
     * Unit tests for the MoodJournal and Menu functionality.
     */
    public static class MoodJournalTest {

        /**
         * Test that getMostFrequentEmotion() correctly identifies the emotion that appears most often across all mood logs.
         */
        @Test
        public void testGetMostFrequentEmotion() {

            // Create a new MoodJournal for testing
            MoodJournal journal = new MoodJournal();

            // Create a list of emotions for the first mood log
            ArrayList<Emotion> emotions1 = new ArrayList<>();
            emotions1.add(HAPPY);
            emotions1.add(HAPPY);

            // Create a second mood log with a different emotion
            ArrayList<Emotion> emotions2 = new ArrayList<>();
            emotions2.add(SAD);

            // Add mood logs to the journal
            journal.addMoodLog(new MoodLogEntry("2026-02-24", 7.0, emotions1));
            journal.addMoodLog(new MoodLogEntry("2026-02-25", 5.0, emotions2));

            // Get the most frequent emotion from the Menu method
            String result = Menu.getMostFrequentEmotion(journal);

            // Assert that the most frequent emotion includes "HAPPY"
            assertTrue(result.contains("HAPPY"));
        }

        /**
         * Test that recommendCopingStrategies() returns correct messages based on mood ratings.
         */
        @Test
        public void testRecommendCopingStrategies() {

            // Create a new MoodJournal
            MoodJournal journal = new MoodJournal();

            // Case 1: No mood logs
            String result = Menu.recommendCopingStrategies(journal);
            assertEquals("No mood logs recorded.", result);

            // Case 2: Mood logs exist but no low moods
            ArrayList<Emotion> emotions = new ArrayList<>();
            emotions.add(CALM);
            journal.addMoodLog(new MoodLogEntry("2026-02-24", 7.0, emotions));
            result = Menu.recommendCopingStrategies(journal);
            assertEquals("No low moods detected. Keep up the good habits!", result);

            // Case 3: Mood logs with a low mood
            journal.addMoodLog(new MoodLogEntry("2026-02-25", 2.5, emotions));
            result = Menu.recommendCopingStrategies(journal);

            // Check that the low mood entry is reported
            assertTrue(result.contains("Low mood detected on 2026-02-25 (Mood: 2.5)"));

            // Check that recommended coping strategies are included
            assertTrue(result.contains("Recommended coping strategies:"));
            assertTrue(result.contains("Talk to a friend or family member"));
            assertTrue(result.contains("Take a walk or do light exercise"));
            assertTrue(result.contains("Practice deep breathing or meditation"));
        }

        /**
         * Tests averageMoodWeek() with 3 entries (fewer than 7).
         */
        @Test
        public void testAverageMoodWeek_fewerThan7() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(HAPPY);
            // Add 3 mood logs with ratings 6, 4, and 8
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 6.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 4.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-03", 8.0, e));
            // Expected average is (6+4+8)/3 = 6.0
            assertEquals(6.0, journal.averageMoodWeek(), 0.001);
        }

        /**
         * Tests averageMoodWeek() returns 0.0 when journal is empty.
         */
        @Test
        public void testAverageMoodWeek_empty() {
            // Create a journal with no entries
            MoodJournal journal = new MoodJournal();
            // Should return 0.0 when there is nothing to average
            assertEquals(0.0, journal.averageMoodWeek(), 0.001);
        }

        /**
         * Tests averageMoodMonth() correctly averages all entries.
         */
        @Test
        public void testAverageMoodMonth() {
            // Create a simple emotion list to attach to each entry
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(CALM);
            // Add 3 mood logs with ratings 5, 3, and 4
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 5.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 3.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-03", 4.0, e));
            // Expected average is (5+3+4)/3 = 4.0
            assertEquals(4.0, journal.averageMoodMonth(), 0.001);
        }

        /**
         * Tests averageMoodMonth() returns 0.0 when journal is empty.
         */
        @Test
        public void testAverageMoodMonth_empty() {
            // Create a journal with no entries
            MoodJournal journal = new MoodJournal();
            // Should return 0.0 when there is nothing to average
            assertEquals(0.0, journal.averageMoodMonth(), 0.001);
        }

        /**
         * Tests bestWorstMoodDays() correctly identifies best and worst entries.
         */
        @Test
        public void testBestWorstMoodDays() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(HAPPY);
            // Add 3 entries: high, low, and middle mood
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 9.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 2.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-03", 6.0, e));
            // Get the result string from the method
            String result = journal.bestWorstMoodDays();
            // Best mood should be on 2026-02-01 with a rating of 9.0
            assertTrue(result.contains("2026-02-01"));
            assertTrue(result.contains("9.0"));
            // Worst mood should be on 2026-02-02 with a rating of 2.0
            assertTrue(result.contains("2026-02-02"));
            assertTrue(result.contains("2.0"));
        }

        /**
         * Tests bestWorstMoodDays() returns correct message when no logs exist.
         */
        @Test
        public void testBestWorstMoodDays_empty() {
            // Create a journal with no entries
            MoodJournal journal = new MoodJournal();
            // Should return this exact message when no mood logs exist
            assertEquals("No mood logs recorded.", journal.bestWorstMoodDays());
        }

        /**
         * Tests moodTrend() correctly detects an increasing mood.
         */
        @Test
        public void testMoodTrend_increasing() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(HAPPY);
            // Add two entries where the second mood is higher than the first
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 4.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 7.0, e));
            // Mood went from 4.0 to 7.0 so it should be increasing
            assertEquals("Mood is increasing.", journal.moodTrend());
        }

        /**
         * Tests moodTrend() correctly detects a decreasing mood.
         */
        @Test
        public void testMoodTrend_decreasing() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(SAD);
            // Add two entries where the second mood is lower than the first
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 8.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 3.0, e));
            // Mood went from 8.0 to 3.0 so it should be decreasing
            assertEquals("Mood is decreasing.", journal.moodTrend());
        }

        /**
         * Tests moodTrend() returns correct message when only one entry exists.
         */
        @Test
        public void testMoodTrend_notEnoughData() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(CALM);
            // Add only one entry — not enough to determine a trend
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 5.0, e));
            // Should return this message since we need at least 2 entries to compare
            assertEquals("Not enough data to determine trend.", journal.moodTrend());
        }

        /**
         * Tests predictNextMood() returns the same value as averageMoodWeek().
         */
        @Test
        public void testPredictNextMood() {
            // Create a fresh journal for this test
            MoodJournal journal = new MoodJournal();
            // Create a simple emotion list to attach to each entry
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(EXCITED);
            // Add two mood logs with ratings 6 and 4
            journal.addMoodLog(new MoodLogEntry("2026-02-01", 6.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-02-02", 4.0, e));
            // Predicted mood should equal the weekly average: (6+4)/2 = 5.0
            assertEquals(5.0, journal.predictNextMood(), 0.001);
        }

        /**
         * Tests that addJournalReflection() correctly saves the date and text
         * to both allEntries and entriesByDate.
         */
        @Test
        public void testAddJournalReflection_savedCorrectly() {

            // Create a new journal
            MoodJournal journal = new MoodJournal();

            // Create and add a reflection entry
            JournalReflectionEntry entry = new JournalReflectionEntry("2026-03-01", "Feeling great today");
            journal.addJournalReflection(entry);

            // Get the entry back from allEntries and cast it to JournalReflectionEntry
            JournalReflectionEntry saved = (JournalReflectionEntry) journal.getAllEntries().get(0);

            // Check date and text are correct
            assertEquals("2026-03-01", saved.getDate());
            assertEquals("Feeling great today", saved.getReflectionText());

            // Check it was also saved in entriesByDate with correct date
            assertNotNull(journal.getEntriesByDate().get("2026-03-01"));
            assertEquals(1, journal.getEntriesByDate().get("2026-03-01").size());
        }

        /**
         * Tests longestMoodStreaks() correctly identifies both positive and negative
         * streaks across a variety of inputs including empty, all positive and mixed.
         */
        @Test
        public void testLongestMoodStreaks() {

            // Create a new journal
            MoodJournal journal = new MoodJournal();

            // Case 1: No mood logs
            assertEquals("No mood logs recorded.", Menu.longestMoodStreaks(journal));

            // Case 2: All positive moods
            ArrayList<Emotion> e = new ArrayList<>();
            e.add(HAPPY);
            journal.addMoodLog(new MoodLogEntry("2026-03-01", 8.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-02", 7.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-03", 9.0, e));
            String result = Menu.longestMoodStreaks(journal);
            assertTrue(result.contains("3 day(s) starting on 2026-03-01"));
            assertTrue(result.contains("No negative streak found."));

            // Case 3: Mixed moods
            journal = new MoodJournal();
            journal.addMoodLog(new MoodLogEntry("2026-03-01", 8.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-02", 9.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-03", 2.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-04", 3.0, e));
            journal.addMoodLog(new MoodLogEntry("2026-03-05", 4.0, e));
            result = Menu.longestMoodStreaks(journal);
            assertTrue(result.contains("2 day(s) starting on 2026-03-01"));
            assertTrue(result.contains("3 day(s) starting on 2026-03-03"));
        }

    }
}