package flyweight;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Game extends Application {
    private static final int TILE_SIZE = 60;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    public static Map createMap(String type) {
        if (type.equals("city")) return new CityMap();
        else return new WildernessMap();
    }

    @Override
    public void start(Stage primaryStage) {
        Map map = createMap("city");
        Canvas canvas = new Canvas(COLS * TILE_SIZE, ROWS * TILE_SIZE);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                Tile tile = map.createTile();
                Color color = TileGraphicFactory.getColor(tile.getType());
                gc.setFill(color);
                gc.fillRect(j * TILE_SIZE, i * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                gc.setStroke(Color.BLACK);
                gc.strokeRect(j * TILE_SIZE, i * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        StackPane root = new StackPane(canvas);
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("RPG Map");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
