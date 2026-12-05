
package org.example.assignment7_3.controller;

import javafx.scene.control.Alert;
import org.example.assignment7_3.dao.CurrencyDao;
import org.example.assignment7_3.entity.Currency;
import org.example.assignment7_3.view.AddCurrencyView;
import org.example.assignment7_3.view.CurrencyView;

import java.util.List;

public class CurrencyController {

    private CurrencyView view;
    private CurrencyDao dao;

    public CurrencyController(CurrencyView view) {
        this.view = view;
        this.dao = new CurrencyDao();

        loadCurrencies();

        view.getConvertButton().setOnAction(e -> convertCurrency());
        view.getAddCurrencyButton().setOnAction(e -> addCurrency());
    }

    private void loadCurrencies() {
        try {
            List<Currency> currencies = dao.getAllCurrencies();

            view.getFromCurrency().getItems().setAll(currencies);
            view.getToCurrency().getItems().setAll(currencies);

            if (!currencies.isEmpty()) {
                view.getFromCurrency().getSelectionModel().selectFirst();
                view.getToCurrency().getSelectionModel().selectFirst();
            }

            view.getMessageLabel().setText("");

        } catch (Exception e) {
            view.getMessageLabel().setText("Database error: " + e.getMessage());
        }
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(view.getAmountField().getText());

            Currency from = view.getFromCurrency().getValue();
            Currency to = view.getToCurrency().getValue();

            if (from == null || to == null) {
                view.getMessageLabel().setText("Please select currencies.");
                return;
            }

            double result = amount * from.getRate() / to.getRate();

            view.getResultLabel().setText("Result: " + result + " " + to.getAbbreviation());
            view.getMessageLabel().setText("");

        } catch (NumberFormatException e) {
            view.getMessageLabel().setText("Please enter a valid amount.");
        } catch (Exception e) {
            view.getMessageLabel().setText("Conversion error: " + e.getMessage());
        }
    }

    private void addCurrency() {
        AddCurrencyView addView = new AddCurrencyView();

        addView.getSaveButton().setOnAction(e -> {
            try {
                String abbreviation = addView.getAbbreviationField().getText().trim();
                String name = addView.getNameField().getText().trim();
                double rate = Double.parseDouble(addView.getRateField().getText());

                if (abbreviation.isEmpty() || name.isEmpty() || rate <= 0) {
                    showMessage("Please enter valid currency details.");
                    return;
                }

                Currency currency = new Currency(abbreviation, name, rate);

                dao.addCurrency(currency);

                addView.getStage().close();

            } catch (NumberFormatException ex) {
                showMessage("Please enter a valid rate.");
            } catch (Exception ex) {
                showMessage("Could not add currency: " + ex.getMessage());
            }
        });

        addView.getStage().showAndWait();
        loadCurrencies();
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Currency Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

