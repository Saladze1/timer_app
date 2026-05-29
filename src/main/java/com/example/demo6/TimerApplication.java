package com.example.timer_app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TimerApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                TimerApplication.class.getResource("login-view.fxml")
        );
        Scene scene = new Scene(loader.load(), 350, 250);
        stage.setTitle("Timer App - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}