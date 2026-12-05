package command;

public class PixelGrid {
    boolean[][] pixels = new boolean[8][8];
    int cursorRow = 0;
    int cursorCol = 0;

    void moveUp()    { if (cursorRow > 0) cursorRow--; }
    void moveDown()  { if (cursorRow < 7) cursorRow++; }
    void moveLeft()  { if (cursorCol > 0) cursorCol--; }
    void moveRight() { if (cursorCol < 7) cursorCol++; }

    void togglePixel() {
        pixels[cursorRow][cursorCol] = !pixels[cursorRow][cursorCol];
    }

    void generateCode() {
        StringBuilder sb = new StringBuilder("int[][] pixelArt = {\n");
        for (int r = 0; r < 8; r++) {
            sb.append("    {");
            for (int c = 0; c < 8; c++) {
                sb.append(pixels[r][c] ? 1 : 0);
                if (c < 7) sb.append(", ");
            }
            sb.append("}");
            if (r < 7) sb.append(",");
            sb.append("\n");
        }
        sb.append("};");
        System.out.println(sb);
    }
}
