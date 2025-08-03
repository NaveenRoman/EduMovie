package com.example.edumovie;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // Import Toast for temporary messages
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout homeScreenLayout;
    private LinearLayout processingScreenLayout;
    private LinearLayout resultScreenLayout;
    private EditText topicInput;
    private TextView movieContentTextView;

    // New buttons
    private Button playVideoButton;
    private Button downloadButton;
    private Button tryAnotherTopicButton; // Re-declare to get reference for new styling
    private Button shareWhatsappButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Link to your XML layout

        // Initialize UI components by finding their IDs
        homeScreenLayout = findViewById(R.id.home_screen_layout);
        processingScreenLayout = findViewById(R.id.processing_screen_layout);
        resultScreenLayout = findViewById(R.id.result_screen_layout);
        topicInput = findViewById(R.id.topic_input);
        movieContentTextView = findViewById(R.id.movie_content);

        Button generateMovieButton = findViewById(R.id.generate_movie_button);

        // Initialize new buttons
        playVideoButton = findViewById(R.id.play_video_button);
        downloadButton = findViewById(R.id.download_button);
        tryAnotherTopicButton = findViewById(R.id.try_another_topic_button); // Get reference for the updated button
        shareWhatsappButton = findViewById(R.id.share_whatsapp_button);


        // Set click listeners for buttons
        generateMovieButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateMovie();
            }
        });

        playVideoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Placeholder for playing video
                Toast.makeText(MainActivity.this, "Playing video (feature not implemented)", Toast.LENGTH_SHORT).show();
            }
        });

        downloadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Placeholder for download functionality
                Toast.makeText(MainActivity.this, "Downloading (feature not implemented)", Toast.LENGTH_SHORT).show();
            }
        });

        tryAnotherTopicButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tryAnotherTopic();
            }
        });

        shareWhatsappButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Placeholder for sharing on WhatsApp
                shareOnWhatsApp();
            }
        });

        // Ensure only home screen is visible initially
        showHomeScreen();
    }

    private void generateMovie() {
        String topic = topicInput.getText().toString().toLowerCase().trim();

        if (topic.isEmpty()) {
            // Show an alert dialog for empty topic
            new AlertDialog.Builder(this)
                    .setTitle("Topic Required")
                    .setMessage("Please enter a topic!")
                    .setPositiveButton("OK", null)
                    .show();
            return; // Stop execution if topic is empty
        }

        // Hide home screen and show processing screen
        showProcessingScreen();

        // Simulate movie generation process with a delay (like setTimeout)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Hide processing screen and show result screen
                showResultScreen();
                displayMovieContent(topic);
            }
        }, 5000); // Simulate a 5-second processing time
    }

    private void displayMovieContent(String topic) {
        String content = "";

        switch (topic) {
            case "matrix":
                content = "<h2>Matrix in Mathematics</h2>\n" +
                        "<p>A matrix is a rectangular array of numbers arranged in rows and columns.</p>\n" +
                        "<p>Let's explore how to add and multiply matrices.</p>\n" +
                        "<p>Definition of a matrix, types of matrices, and basic operations.</p>";
                break;
            case "reproduction":
                content = "<h2>Reproduction in Biology</h2>\n" +
                        "<p>Reproduction is essential for the survival of species.</p>\n" +
                        "<p>There are two main types: sexual and asexual reproduction.</p>\n" +
                        "<p>Examples of organisms that reproduce sexually and asexually.</p>";
                break;
            case "mirror image":
                content = "<h2>Mirror Image in Physics</h2>\n" +
                        "<p>A mirror image is what you see when you look into a mirror.</p>\n" +
                        "<p>The law of reflection states that the angle of incidence equals the angle of reflection.</p>\n" +
                        "<p>Applications of mirrors in daily life.</p>";
                break;
            case "taj mahal":
                content = "<h2>Construction of the Taj Mahal in Social Studies</h2>\n" +
                        "<p>The Taj Mahal was built by Emperor Shah Jahan in memory of his wife Mumtaz Mahal.</p>\n" +
                        "<p>Construction began in 1632 and took over 20 years to complete.</p>\n" +
                        "<p>It is a UNESCO World Heritage site and a symbol of love.</p>";
                break;
            default:
                content = "<p>Sorry, we don't have content for that topic yet!</p>";
                break;
        }

        // To display HTML content in a TextView, you need to use Html.fromHtml()
        // Note: Basic HTML tags like h2, p, br are supported. More complex CSS/JS won't work.
        movieContentTextView.setText(Html.fromHtml(content, Html.FROM_HTML_MODE_COMPACT));
    }

    private void tryAnotherTopic() {
        // Clear input and show home screen
        topicInput.setText("");
        showHomeScreen();
    }

    private void shareOnWhatsApp() {
        // This is a basic example. You might want to share the movie content or a link.
        String shareText = "Check out this EduMovie I generated on '" + topicInput.getText().toString() + "'! #EduMovieApp";

        Intent whatsappIntent = new Intent(Intent.ACTION_SEND);
        whatsappIntent.setType("text/plain");
        whatsappIntent.setPackage("com.whatsapp"); // Specify WhatsApp package
        whatsappIntent.putExtra(Intent.EXTRA_TEXT, shareText);

        try {
            startActivity(whatsappIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(MainActivity.this, "WhatsApp is not installed.", Toast.LENGTH_SHORT).show();
        }
    }

    // Helper methods to control screen visibility
    private void showHomeScreen() {
        homeScreenLayout.setVisibility(View.VISIBLE);
        processingScreenLayout.setVisibility(View.GONE);
        resultScreenLayout.setVisibility(View.GONE);
    }

    private void showProcessingScreen() {
        homeScreenLayout.setVisibility(View.GONE);
        processingScreenLayout.setVisibility(View.VISIBLE);
        resultScreenLayout.setVisibility(View.GONE);
    }

    private void showResultScreen() {
        homeScreenLayout.setVisibility(View.GONE);
        processingScreenLayout.setVisibility(View.GONE);
        resultScreenLayout.setVisibility(View.VISIBLE);
    }
}
