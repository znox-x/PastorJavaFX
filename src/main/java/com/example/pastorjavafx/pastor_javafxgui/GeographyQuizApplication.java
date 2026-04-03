package com.example.pastorjavafx.pastor_javafxgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GeographyQuizApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GeographyQuizApplication.class.getResource("geography-quiz-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Geography Quiz");
        stage.setScene(scene);
        stage.show();
    }
}
