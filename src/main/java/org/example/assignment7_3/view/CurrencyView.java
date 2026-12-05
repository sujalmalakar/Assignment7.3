package org.example.assignment7_3.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.assignment7_3.entity.Currency;

public class CurrencyView {

    private GridPane grid;
    private TextField amountField;
    private ComboBox<Currency> fromCurrency;
    private ComboBox<Currency> toCurrency;
    private Button convertButton;
    private Button addCurrencyButton;
    private Label resultLabel;
    private Label messageLabel;

    public CurrencyView() {
        grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        amountField = new TextField();

        fromCurrency = new ComboBox<>();
        toCurrency = new ComboBox<>();

        convertButton = new Button("Convert");
        addCurrencyButton = new Button("Add Currency");

        resultLabel = new Label("Result:");
        messageLabel = new Label();

        grid.add(new Label("Amount:"), 0, 0);
        grid.add(amountField, 1, 0);

        grid.add(new Label("From:"), 0, 1);
        grid.add(fromCurrency, 1, 1);

        grid.add(new Label("To:"), 0, 2);
        grid.add(toCurrency, 1, 2);

        grid.add(convertButton, 0, 3);
        grid.add(addCurrencyButton, 1, 3);

        grid.add(resultLabel, 0, 4, 2, 1);
        grid.add(messageLabel, 0, 5, 2, 1);
    }

    public GridPane getGrid() {
        return grid;
    }

    public TextField getAmountField() {
        return amountField;
    }

    public ComboBox<Currency> getFromCurrency() {
        return fromCurrency;
    }

    public ComboBox<Currency> getToCurrency() {
        return toCurrency;
    }

    public Button getConvertButton() {
        return convertButton;
    }

    public Button getAddCurrencyButton() {
        return addCurrencyButton;
    }

    public Label getResultLabel() {
        return resultLabel;
    }

    public Label getMessageLabel() {
        return messageLabel;
    }
}
