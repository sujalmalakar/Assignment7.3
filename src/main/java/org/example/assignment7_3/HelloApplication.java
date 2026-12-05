package org.example.assignment7_3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.assignment7_3.controller.CurrencyController;
import org.example.assignment7_3.view.CurrencyView;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        CurrencyView view = new CurrencyView();

        new CurrencyController(view);

        Scene scene = new Scene(view.getGrid(), 400, 300);

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
