package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class VisibilityApp extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Произвольный Label");
        TextField textField = new TextField("Текстовое поле");
        ProgressBar progressBar = new ProgressBar(0.6);
        Slider slider = new Slider(0, 100, 50);

        CheckBox cbLabel = new CheckBox("Показать Label");
        cbLabel.setSelected(true);
        cbLabel.setOnAction(e -> {
            label.setVisible(cbLabel.isSelected());
            label.setManaged(cbLabel.isSelected());
        });

        CheckBox cbText = new CheckBox("Показать TextField");
        cbText.setSelected(true);
        cbText.setOnAction(e -> {
            textField.setVisible(cbText.isSelected());
            textField.setManaged(cbText.isSelected());
        });

        CheckBox cbProgress = new CheckBox("Показать ProgressBar");
        cbProgress.setSelected(true);
        cbProgress.setOnAction(e -> {
            progressBar.setVisible(cbProgress.isSelected());
            progressBar.setManaged(cbProgress.isSelected());
        });

        CheckBox cbSlider = new CheckBox("Показать Slider");
        cbSlider.setSelected(true);
        cbSlider.setOnAction(e -> {
            slider.setVisible(cbSlider.isSelected());
            slider.setManaged(cbSlider.isSelected());
        });

        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(15);
        root.setVgap(10);

        root.add(label, 0, 0);
        root.add(cbLabel, 1, 0);

        root.add(textField, 0, 1);
        root.add(cbText, 1, 1);

        root.add(progressBar, 0, 2);
        root.add(cbProgress, 1, 2);

        root.add(slider, 0, 3);
        root.add(cbSlider, 1, 3);

        stage.setTitle("Скрытие и показ виджетов");
        stage.setScene(new Scene(root, 450, 220));
        stage.show();
    }
}