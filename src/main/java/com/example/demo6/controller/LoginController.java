package com.example.timer_app.controller;

import com.example.timer_app.TimerApplication;
import com.example.timer_app.util.Database;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter both username and password.");
            return;
        }

        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT id FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Login success — open the timer window
                FXMLLoader loader = new FXMLLoader(
                        TimerApplication.class.getResource("timer-view.fxml")
                );
                Scene scene = new Scene(loader.load(), 400, 300);

                TimerController timerController = loader.getController();
                timerController.setUsername(username);

                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setTitle("Timer App - " + username);
                stage.setScene(scene);
            } else {
                messageLabel.setText("Invalid username or password.");
            }

        } catch (Exception e) {
            messageLabel.setText("Connection error: " + e.getMessage());
        }
    }
}