package com.example.pastorjavafx.pastor_javafxgui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class NumberCounterController {
    public Label countLabel;
    public Button decreaseButton;
    public Button increaseButton;

    public void onIncreaseButtonClicked() {
        int curr = Integer.parseInt(countLabel.getText());
        countLabel.setText(String.valueOf(++curr));
    }

    public void onDecreaseButtonClicked() {
        int curr = Integer.parseInt(countLabel.getText());
        countLabel.setText(String.valueOf(--curr));
    }
}
