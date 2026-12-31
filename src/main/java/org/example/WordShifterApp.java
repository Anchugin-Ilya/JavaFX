package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class WordShifterApp extends Application {

    @Override
    public void start(Stage stage) {
        TextField leftField = new TextField();
        leftField.setPromptText("Введите текст...");
        leftField.setPrefWidth(200);

        TextField rightField = new TextField();
        rightField.setPromptText("Сюда перелетит текст");
        rightField.setPrefWidth(200);
        rightField.setEditable(false);

        Button arrowButton = new Button("→");
        arrowButton.setPrefWidth(50);

        boolean[] leftToRight = {true};

        arrowButton.setOnAction(e -> {
            if (leftToRight[0]) {
                rightField.setText(leftField.getText());
                leftField.clear();
                arrowButton.setText("←");
                leftField.setEditable(false);
                rightField.setEditable(true);
            } else {
                leftField.setText(rightField.getText());
                rightField.clear();
                arrowButton.setText("→");
                leftField.setEditable(true);
                rightField.setEditable(false);
            }
            leftToRight[0] = !leftToRight[0];
        });

        HBox root = new HBox(10, leftField, arrowButton, rightField);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        stage.setTitle("Перекидыватель слов");
        stage.setScene(new Scene(root, 520, 90));
        stage.show();
    }
}