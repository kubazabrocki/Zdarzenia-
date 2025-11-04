package org.example.zdarzenia;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ShapeController extends Application {

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        Scene scene = new Scene(root, 400, 300);

        Circle circle = new Circle(200, 150, 30);
        circle.setFill(Color.LIGHTGRAY);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(1);
        root.getChildren().add(circle);

        scene.setOnKeyPressed((KeyEvent e) -> {
            double x = circle.getCenterX();
            double y = circle.getCenterY();
            double r = circle.getRadius();

            switch (e.getCode()) {
                case UP -> circle.setCenterY(y - 10);
                case DOWN -> circle.setCenterY(y + 10);
                case LEFT -> circle.setCenterX(x - 10);
                case RIGHT -> circle.setCenterX(x + 10);
                case ENTER, PLUS -> circle.setRadius(r + 5);
                case BACK_SPACE, MINUS -> {
                    if (r > 5) circle.setRadius(r - 5);
                }
            }
        });

        circle.setOnMouseMoved((MouseEvent e) -> {
            circle.setStroke(Color.BLUE);
            circle.setStrokeWidth(3);
        });

        circle.setOnMouseExited((MouseEvent e) -> {
            circle.setStroke(Color.BLACK);
            circle.setStrokeWidth(1);
        });

        primaryStage.setTitle("Sterownik Kształtu");
        primaryStage.setScene(scene);
        primaryStage.show();
        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
