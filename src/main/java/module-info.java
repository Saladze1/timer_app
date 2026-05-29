module com.example.timer_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.timer_app to javafx.fxml;
    opens com.example.timer_app.controller to javafx.fxml;

    exports com.example.timer_app;
}