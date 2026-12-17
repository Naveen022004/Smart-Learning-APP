package com.example.smartlearning;

import org.junit.Test;
import static org.junit.Assert.*;

public class LearningUtilsTest {
    @Test public void matchesCourseByTitleIgnoringCase() {
        assertTrue(LearningUtils.matchesCourse("Java for Beginners", "Programming", "JAVA"));
    }

    @Test public void matchesCourseByCategory() {
        assertTrue(LearningUtils.matchesCourse("Python Basics", "Programming", "program"));
    }

    @Test public void emptyQueryMatchesAllCourses() {
        assertTrue(LearningUtils.matchesCourse("Python Basics", "Programming", ""));
    }

    @Test public void progressIsCalculatedAndBounded() {
        assertEquals(40, LearningUtils.progressPercent(2, 5));
        assertEquals(0, LearningUtils.progressPercent(1, 0));
        assertEquals(100, LearningUtils.progressPercent(9, 5));
        assertEquals(0, LearningUtils.progressPercent(-2, 5));
    }
}
