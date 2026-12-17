package com.example.smartlearning;

import java.util.Locale;

public final class LearningUtils {
    private LearningUtils() { }

    public static boolean matchesCourse(String title, String category, String query) {
        String needle = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        String safeTitle = title == null ? "" : title.toLowerCase(Locale.ROOT);
        String safeCategory = category == null ? "" : category.toLowerCase(Locale.ROOT);
        return safeTitle.contains(needle) || safeCategory.contains(needle);
    }

    public static int progressPercent(int completed, int total) {
        if (total <= 0) return 0;
        int safeCompleted = Math.max(0, Math.min(completed, total));
        return safeCompleted * 100 / total;
    }
}
