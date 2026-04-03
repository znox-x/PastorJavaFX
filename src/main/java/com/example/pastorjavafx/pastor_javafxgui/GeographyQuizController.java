package com.example.pastorjavafx.pastor_javafxgui;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class GeographyQuizController {
    public VBox panel1;
    public VBox panel2;
    public VBox panel3;
    public VBox panel4;

    public TextField question1TextField;
    public TextField question2TextField;
    public TextField question3TextField;

    public Button backButton;
    public Button nextButton;

    public Label scoreLabel;

    private int q1 = 0, q2 = 0, q3 = 0;
    private int currentPanel = 1;

    public void onBackButtonClicked() {
        if (currentPanel == 4) {
            nextButton.setVisible(true);
            nextButton.setManaged(true);
        }

        updateScore();
        managePrevious();

        if (currentPanel == 1) {
            backButton.setVisible(false);
            backButton.setManaged(false);
        }
    }

    public void onNextButtonClicked() {
        if (currentPanel == 1) {
            backButton.setVisible(true);
            backButton.setManaged(true);
        }

        updateScore();
        manageNext();

        if (currentPanel == 4) {
            nextButton.setVisible(false);
            nextButton.setManaged(false);
        }
    }

    private void updateScore() {
        switch (currentPanel) {
            case 1: if (question1TextField.getText().equals("Paris")){
                        q1 = 1;
                    } else {
                        q1 = 0;
                    }
                    break;
            case 2: if (question2TextField.getText().equals("Tokyo")){
                        q2 = 1;
                    } else {
                        q2 = 0;
                    }
                    break;
            case 3: if (question3TextField.getText().equals("Berlin")){
                        q3 = 1;
                    } else {
                        q3 = 0;
                    }
                    break;
        }

        scoreLabel.setText("Your score: " + (q1+q2+q3) + "/3");
    }

    private void managePrevious() {
        VBox panel = getCurrentPanel(currentPanel);
        panel.setVisible(false);
        panel.setManaged(false);

        panel = getCurrentPanel(--currentPanel);
        panel.setVisible(true);
        panel.setManaged(true);
    }

    private void manageNext() {
        VBox panel = getCurrentPanel(currentPanel);
        panel.setVisible(false);
        panel.setManaged(false);

        panel = getCurrentPanel(++currentPanel);
        panel.setVisible(true);
        panel.setManaged(true);
    }

    private VBox getCurrentPanel(int currentPanel) {
        switch (currentPanel) {
            case 1: return panel1;
            case 2: return panel2;
            case 3: return panel3;
            case 4: return panel4;
        }
        return panel1;
    }
}
