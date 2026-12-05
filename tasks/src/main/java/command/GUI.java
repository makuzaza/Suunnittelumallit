package command;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GUI extends Application {
    private static final int CELL_SIZE = 50;
    private Rectangle[][] cells = new Rectangle[8][8];
    private PixelGrid grid;
    private PixelEditor editor;

    @Override
    public void start(Stage primaryStage) {
        grid = new PixelGrid();

        Command moveUp      = new MoveCursorUpCommand(grid);
        Command moveDown    = new MoveCursorDownCommand(grid);
        Command moveLeft    = new MoveCursorLeftCommand(grid);
        Command moveRight   = new MoveCursorRightCommand(grid);
        Command togglePixel = new TogglePixelCommand(grid);
        Command generateCode = new GenerateCodeCommand(grid);

        editor = new PixelEditor(moveUp, moveDown, moveLeft, moveRight, togglePixel, generateCode);

        GridPane gridPane = new GridPane();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Rectangle rect = new Rectangle(CELL_SIZE, CELL_SIZE);
                rect.setStroke(Color.GRAY);
                cells[r][c] = rect;
                gridPane.add(rect, c, r);
            }
        }

        Button createCodeBtn = new Button("Create Code");
        createCodeBtn.setOnAction(e -> {
            editor.generateCode();
            drawGrid();
        });

        VBox layout = new VBox(10, gridPane, createCodeBtn);
        layout.setStyle("-fx-padding: 10;");

        Scene scene = new Scene(layout, 420, 470);
        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            KeyCode key = e.getCode();
            if      (key == KeyCode.UP)    editor.moveCursorUp();
            else if (key == KeyCode.DOWN)  editor.moveCursorDown();
            else if (key == KeyCode.LEFT)  editor.moveCursorLeft();
            else if (key == KeyCode.RIGHT) editor.moveCursorRight();
            else if (key == KeyCode.SPACE) editor.togglePixel();
            else return;
            drawGrid();
            e.consume();
        });

        drawGrid();
        primaryStage.setTitle("Pixel Art Editor");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void drawGrid() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                boolean isOn     = grid.pixels[r][c];
                boolean isCursor = (r == grid.cursorRow && c == grid.cursorCol);
                if (isCursor) {
                    cells[r][c].setFill(isOn ? Color.BLUE : Color.LIGHTBLUE);
                } else {
                    cells[r][c].setFill(isOn ? Color.BLACK : Color.WHITE);
                }
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
