package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.LinkedHashMap;
import java.util.Map;

public class TextFlagApp extends Application {

    private final Map<String, Color> colorMap = new LinkedHashMap<>();

    @Override
    public void start(Stage stage) {
        colorMap.put("Красный", Color.RED);
        colorMap.put("Зелёный", Color.GREEN);
        colorMap.put("Белый", Color.WHITE);
        colorMap.put("Синий", Color.BLUE);
        colorMap.put("Жёлтый", Color.YELLOW);

        ToggleGroup topGroup = new ToggleGroup();
        ToggleGroup middleGroup = new ToggleGroup();
        ToggleGroup bottomGroup = new ToggleGroup();

        VBox topBox = createColorChooser("Верхняя полоса", topGroup, "Красный");
        VBox middleBox = createColorChooser("Средняя полоса", middleGroup, "Зелёный");
        VBox bottomBox = createColorChooser("Нижняя полоса", bottomGroup, "Белый");

        HBox choosers = new HBox(20, topBox, middleBox, bottomBox);

        Rectangle topRect = new Rectangle(240, 50);
        Rectangle middleRect = new Rectangle(240, 50);
        Rectangle bottomRect = new Rectangle(240, 50);

        topRect.setFill(Color.RED);
        middleRect.setFill(Color.GREEN);
        bottomRect.setFill(Color.WHITE);
        bottomRect.setStroke(Color.GRAY);

        VBox flagView = new VBox(topRect, middleRect, bottomRect);

        Label resultLabel = new Label("Красный, Зелёный, Белый");
        Button drawButton = new Button("Нарисовать");

        drawButton.setOnAction(e -> {
            RadioButton topSel = (RadioButton) topGroup.getSelectedToggle();
            RadioButton middleSel = (RadioButton) middleGroup.getSelectedToggle();
            RadioButton bottomSel = (RadioButton) bottomGroup.getSelectedToggle();

            if (topSel == null || middleSel == null || bottomSel == null) {
                resultLabel.setText("Выберите цвет для каждой полосы!");
                return;
            }

            String topColor = topSel.getText();
            String middleColor = middleSel.getText();
            String bottomColor = bottomSel.getText();

            topRect.setFill(colorMap.get(topColor));
            middleRect.setFill(colorMap.get(middleColor));
            bottomRect.setFill(colorMap.get(bottomColor));

            resultLabel.setText(topColor + ", " + middleColor + ", " + bottomColor);
        });

        VBox root = new VBox(15, choosers, flagView, drawButton, resultLabel);
        root.setPadding(new Insets(15));

        stage.setTitle("Текстовый флаг");
        stage.setResizable(false);
        stage.setScene(new Scene(root, 560, 460));
        stage.show();
    }

    private VBox createColorChooser(String title, ToggleGroup group, String defaultColor) {
        VBox box = new VBox(5);
        box.getChildren().add(new Label(title));
        for (String colorName : colorMap.keySet()) {
            RadioButton rb = new RadioButton(colorName);
            rb.setToggleGroup(group);
            if (colorName.equals(defaultColor)) {
                rb.setSelected(true);
            }
            box.getChildren().add(rb);
        }
        return box;
    }
}