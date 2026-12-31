package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Locale;

public class RestaurantApp extends Application {

    private static class DishRow {
        CheckBox checkBox;
        Spinner<Integer> spinner;
        String name;
        double price;
    }

    @Override
    public void start(Stage stage) {
        String[] dishNames = {"Пицца Маргарита", "Бургер", "Паста Карбонара", "Салат Цезарь", "Чай"};
        double[] dishPrices = {550.0, 350.0, 450.0, 300.0, 100.0};

        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(15);
        root.setVgap(10);

        DishRow[] rows = new DishRow[dishNames.length];

        for (int i = 0; i < dishNames.length; i++) {
            DishRow row = new DishRow();
            row.name = dishNames[i];
            row.price = dishPrices[i];

            row.checkBox = new CheckBox(dishNames[i] + String.format(Locale.ROOT, " (%.2f руб.)", dishPrices[i]));
            row.spinner = new Spinner<>(1, 20, 1);
            row.spinner.setPrefWidth(70);
            row.spinner.setDisable(true);

            row.checkBox.setOnAction(e -> row.spinner.setDisable(!row.checkBox.isSelected()));

            rows[i] = row;
            root.add(row.checkBox, 0, i);
            root.add(new Label("Кол-во:"), 1, i);
            root.add(row.spinner, 2, i);
        }

        Button orderButton = new Button("Оформить заказ");
        orderButton.setOnAction(e -> showReceipt(stage, rows));
        root.add(orderButton, 0, dishNames.length, 3, 1);

        stage.setTitle("Заказ в ресторане");
        stage.setScene(new Scene(root, 500, 320));
        stage.show();
    }

    private void showReceipt(Stage owner, DishRow[] rows) {
        StringBuilder receipt = new StringBuilder();
        receipt.append("=== ЧЕК ===\n");
        double totalSum = 0.0;
        boolean anySelected = false;

        for (DishRow row : rows) {
            if (row.checkBox.isSelected()) {
                anySelected = true;
                int count = row.spinner.getValue();
                double sum = count * row.price;
                totalSum += sum;
                receipt.append(String.format(Locale.ROOT, "%s | %d шт. | %.2f руб.%n",
                        row.name, count, sum));
            }
        }

        if (!anySelected) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Выберите хотя бы одно блюдо!");
            alert.initOwner(owner);
            alert.showAndWait();
            return;
        }

        receipt.append("------------------------------\n");
        receipt.append(String.format(Locale.ROOT, "ИТОГО: %.2f руб.%n", totalSum));

        Stage dialog = new Stage();
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.initOwner(owner);
        dialog.setTitle("Чек");

        TextArea textArea = new TextArea(receipt.toString());
        textArea.setEditable(false);

        Scene scene = new Scene(new javafx.scene.layout.StackPane(textArea), 400, 300);
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}