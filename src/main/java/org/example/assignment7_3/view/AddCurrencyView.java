package org.example.assignment7_3.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AddCurrencyView {

    private Stage stage;
    private TextField abbreviationField;
    private TextField nameField;
    private TextField rateField;
    private Button saveButton;

    public AddCurrencyView() {
        stage = new Stage();

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        abbreviationField = new TextField();
        nameField = new TextField();
        rateField = new TextField();
        saveButton = new Button("Save");

        grid.add(new Label("Abbreviation:"), 0, 0);
        grid.add(abbreviationField, 1, 0);

        grid.add(new Label("Currency name:"), 0, 1);
        grid.add(nameField, 1, 1);

        grid.add(new Label("Rate:"), 0, 2);
        grid.add(rateField, 1, 2);

        grid.add(saveButton, 1, 3);

        stage.setTitle("Add Currency");
        stage.setScene(new Scene(grid, 350, 200));
    }

    public Stage getStage() {
        return stage;
    }

    public TextField getAbbreviationField() {
        return abbreviationField;
    }

    public TextField getNameField() {
        return nameField;
    }

    public TextField getRateField() {
        return rateField;
    }

    public Button getSaveButton() {
        return saveButton;
    }
}
