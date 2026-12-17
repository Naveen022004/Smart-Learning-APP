package com.example.smartlearning;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private LinearLayout courseContainer;
    private EditText searchInput;
    private SharedPreferences preferences;
    private final List<Course> courses = Arrays.asList(
            new Course("Java for Beginners", "Programming", "Learn variables, conditions, loops and object-oriented programming.", "4.8", "12 lessons"),
            new Course("Python Fundamentals", "Programming", "Build a strong foundation in Python syntax and problem solving.", "4.9", "10 lessons"),
            new Course("Introduction to Machine Learning", "AI / ML", "Explore datasets, model training and core machine-learning ideas.", "4.7", "8 lessons"),
            new Course("Android App Development", "Development", "Understand Android components and build your first mobile app.", "4.8", "14 lessons"),
            new Course("UI/UX Design Basics", "Design", "Learn user research, wireframes and interface design principles.", "4.6", "7 lessons")
    );

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        preferences = getSharedPreferences("smart_learning", MODE_PRIVATE);
        courseContainer = findViewById(R.id.courseContainer);
        searchInput = findViewById(R.id.searchInput);
        TextView greeting = findViewById(R.id.greetingText);
        String name = preferences.getString("user_name", "Learner");
        greeting.setText("Welcome, " + name);
        findViewById(R.id.signOutButton).setOnClickListener(v -> {
            preferences.edit().putBoolean("signed_in", false).apply();
            Toast.makeText(this, "You have signed out", Toast.LENGTH_SHORT).show();
            finish();
        });
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { renderCourses(s.toString()); }
            @Override public void afterTextChanged(Editable s) {}
        });
        renderCourses("");
        updateProgress();
    }

    private void renderCourses(String query) {
        courseContainer.removeAllViews();
        String filter = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int visible = 0;
        for (Course course : courses) {
            if (!(course.title.toLowerCase(Locale.ROOT).contains(filter) ||
                    course.category.toLowerCase(Locale.ROOT).contains(filter))) continue;
            visible++;
            View card = getLayoutInflater().inflate(R.layout.item_course, courseContainer, false);
            ((TextView) card.findViewById(R.id.courseTitle)).setText(course.title);
            ((TextView) card.findViewById(R.id.courseCategory)).setText(course.category + "  •  " + course.duration);
            ((TextView) card.findViewById(R.id.courseDescription)).setText(course.description);
            Button open = card.findViewById(R.id.openCourseButton);
            Button bookmark = card.findViewById(R.id.bookmarkButton);
            String key = bookmarkKey(course);
            bookmark.setText(preferences.getBoolean(key, false) ? "★ Saved" : "☆ Save");
            bookmark.setOnClickListener(v -> {
                boolean saved = !preferences.getBoolean(key, false);
                preferences.edit().putBoolean(key, saved).apply();
                bookmark.setText(saved ? "★ Saved" : "☆ Save");
                Toast.makeText(this, saved ? "Course saved" : "Course removed from saved", Toast.LENGTH_SHORT).show();
            });
            open.setOnClickListener(v -> showCourse(course));
            courseContainer.addView(card);
        }
        TextView empty = findViewById(R.id.emptyText);
        empty.setVisibility(visible == 0 ? View.VISIBLE : View.GONE);
    }

    private String bookmarkKey(Course course) {
        return "saved_" + course.title.replaceAll("[^A-Za-z0-9]", "_");
    }

    private void showCourse(Course course) {
        new AlertDialog.Builder(this)
                .setTitle(course.title)
                .setMessage(course.description + "\n\nCategory: " + course.category +
                        "\nContent: " + course.duration +
                        "\n\nThis sample course page is a starter experience. Add lesson content to publish a complete course.")
                .setPositiveButton("Mark complete", (dialog, which) -> {
                    preferences.edit().putBoolean("completed_" + bookmarkKey(course), true).apply();
                    updateProgress();
                    Toast.makeText(this, "Course marked complete", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Close", null)
                .show();
    }

    private void updateProgress() {
        int completed = 0;
        for (Course course : courses) {
            if (preferences.getBoolean("completed_" + bookmarkKey(course), false)) completed++;
        }
        TextView progress = findViewById(R.id.progressText);
        progress.setText(completed + " of " + courses.size() + " courses completed");
        TextView percentage = findViewById(R.id.progressPercent);
        percentage.setText((completed * 100 / courses.size()) + "%");
    }

    private static class Course {
        final String title, category, description, rating, duration;
        Course(String title, String category, String description, String rating, String duration) {
            this.title = title; this.category = category; this.description = description;
            this.rating = rating; this.duration = duration;
        }
    }
}
