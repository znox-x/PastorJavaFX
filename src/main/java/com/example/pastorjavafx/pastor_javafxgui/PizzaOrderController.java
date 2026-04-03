package com.example.pastorjavafx.pastor_javafxgui;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class PizzaOrderController {
    public ComboBox pizzaSizeChoice;
    public ComboBox pizzaToppingsChoice;
    public ComboBox extraCheeseChoice;
    public Button calculateButton;
    public Label totalLabel;

    public void onCalculateButtonClick() {
        int total = 0;

        switch (pizzaSizeChoice.getValue().toString()) {
            case "Small": total += 10; break;
            case "Medium": total += 15; break;
            case "Large": total += 20; break;
        }

        switch (pizzaToppingsChoice.getValue().toString()) {
            case "Mushrooms":
            case "Pepperoni":
            case "Onions": total += 2; break;
        }

        if (extraCheeseChoice.getValue().toString().equals("Yes")) {
            total += 3;
        }

        totalLabel.setText(String.valueOf(total));
    }
}
