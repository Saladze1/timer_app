package com.example.timer_app.controller;

import com.example.timer_app.util.Database;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TimerController {

    @FXML private Label timerLabel;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private Button resetButton;
    @FXML private Label statusLabel;

    private Timeline timeline;
    private int elapsedSeconds = 0;
    private String username;

    public void setUsername(String username) {
        this.username = username;
    }

    @FXML
    private void handleStart() {
        if (timeline != null && timeline.getStatus() == Animation.Status.RUNNING) {
            return; // Already running
        }
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            elapsedSeconds++;
            updateTimerDisplay();
        }));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
        statusLabel.setText("Timer is running...");
        startButton.setDisable(true);
        stopButton.setDisable(false);
    }

    @FXML
    private void handleStop() {
        if (timeline != null) {
            timeline.stop();
        }
        statusLabel.setText("Stopped at " + formatTime(elapsedSeconds));
        startButton.setDisable(false);
        stopButton.setDisable(true);
        saveSessionToDatabase();
    }

    @FXML
    private void handleReset() {
        if (timeline != null) {
            timeline.stop();
        }
        elapsedSeconds = 0;
        updateTimerDisplay();
        statusLabel.setText("Timer reset.");
        startButton.setDisable(false);
        stopButton.setDisable(true);
    }

    private void updateTimerDisplay() {
        timerLabel.setText(formatTime(elapsedSeconds));
    }

    private String formatTime(int totalSeconds) {
        int hours   = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    private void saveSessionToDatabase() {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO timer_sessions (username, elapsed_seconds) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setInt(2, elapsedSeconds);
            stmt.executeUpdate();
            statusLabel.setText("Session saved! (" + formatTime(elapsedSeconds) + ")");
        } catch (Exception e) {
            statusLabel.setText("Save error: " + e.getMessage());
        }
    }
}