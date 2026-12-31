package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Locale;

public class CalculatorApp extends Application {

    private double accumulator = 0;
    private String pendingOp = null;
    private boolean startNewNumber = true;

    @Override
    public void start(Stage stage) {
        TextField display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        display.setPrefHeight(40);

        GridPane root = new GridPane();
        root.setPadding(new Insets(10));
        root.setHgap(5);
        root.setVgap(5);
        root.add(display, 0, 0, 4, 1);

        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"±", "0", ".", "+"}
        };

        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                String label = buttons[r][c];
                Button btn = new Button(label);
                btn.setPrefSize(60, 50);
                btn.setOnAction(e -> handleButton(label, display, stage));
                root.add(btn, c, r + 1);
            }
        }

        Button clearBtn = new Button("C");
        clearBtn.setPrefSize(60, 50);
        clearBtn.setOnAction(e -> {
            accumulator = 0;
            pendingOp = null;
            startNewNumber = true;
            display.setText("0");
        });
        root.add(clearBtn, 0, 5);

        Button equalsBtn = new Button("=");
        equalsBtn.setPrefSize(190, 50);
        equalsBtn.setOnAction(e -> handleButton("=", display, stage));
        root.add(equalsBtn, 1, 5, 3, 1);

        stage.setTitle("Калькулятор");
        stage.setResizable(false);
        stage.setScene(new Scene(root, 270, 330));
        stage.show();
    }

    private void handleButton(String label, TextField display, Stage owner) {
        if (label.matches("[0-9.]")) {
            if (startNewNumber) {
                display.setText(label.equals(".") ? "0." : label);
                startNewNumber = false;
            } else {
                if (label.equals(".") && display.getText().contains(".")) {
                    return;
                }
                display.setText(display.getText() + label);
            }
        } else if (label.equals("±")) {
            double val = Double.parseDouble(display.getText());
            val = -val;
            display.setText(formatNumber(val));
        } else if (label.equals("+") || label.equals("-") || label.equals("*") || label.equals("/")) {
            double current = Double.parseDouble(display.getText());
            if (pendingOp != null) {
                if (!applyOperation(current, display, owner)) {
                    return;
                }
            } else {
                accumulator = current;
            }
            pendingOp = label;
            startNewNumber = true;
        } else if (label.equals("=")) {
            double current = Double.parseDouble(display.getText());
            if (pendingOp != null) {
                if (applyOperation(current, display, owner)) {
                    pendingOp = null;
                    startNewNumber = true;
                }
            }
        }
    }

    private boolean applyOperation(double current, TextField display, Stage owner) {
        switch (pendingOp) {
            case "+" -> accumulator += current;
            case "-" -> accumulator -= current;
            case "*" -> accumulator *= current;
            case "/" -> {
                if (Math.abs(current) < 1e-12) {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Деление на ноль!");
                    alert.initOwner(owner);
                    alert.showAndWait();
                    return false;
                }
                accumulator /= current;
            }
            default -> { }
        }
        display.setText(formatNumber(accumulator));
        return true;
    }

    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.format(Locale.ROOT, "%d", (long) value);
        }
        return String.format(Locale.ROOT, "%.6f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}