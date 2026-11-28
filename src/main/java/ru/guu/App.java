package ru.guu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class App extends Application {
    private Game game;
    private Label scoreLabel, collisionsLabel;
    private Scene scene;

    @Override public void start(Stage stage) {
        game=new Game();
        Pane field=new Pane();
        field.setPrefSize(Game.WIDTH,Game.HEIGHT);
        field.setStyle("-fx-background-color: #eeeeee;");
        field.getChildren().addAll(game.getObstacles());
        field.getChildren().add(game.getPlayer());

        scoreLabel=new Label(); collisionsLabel=new Label();
        scoreLabel.setFont(new Font(16)); collisionsLabel.setFont(new Font(16));
        Button restart=new Button("Начать заново");
        restart.setOnAction(e -> { game.restart(); updateLabels(); root.requestFocus(); });

        VBox root=new VBox(8,scoreLabel,collisionsLabel,restart,field);
        root.setPadding(new Insets(10)); root.setFocusTraversable(true);
        scene=new Scene(root);
        scene.setOnKeyPressed(e -> {
            KeyCode key=e.getCode();
            if(key==KeyCode.UP||key==KeyCode.DOWN||key==KeyCode.LEFT||key==KeyCode.RIGHT) {
                game.handleKeyPress(key); updateLabels();
            }
        });
        updateLabels();
        stage.setTitle("ЛЗ15 — Простая игра");
        stage.setScene(scene); stage.show();
        root.requestFocus();
    }
    private void updateLabels() {
        scoreLabel.setText("Счёт: "+game.getScore());
        collisionsLabel.setText("Столкновения за сеанс: "+game.getCollisions());
    }
    public static void main(String[] args){ launch(args); }
}
