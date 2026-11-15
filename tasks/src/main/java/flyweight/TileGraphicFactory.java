package flyweight;

import javafx.scene.paint.Color;
import java.util.HashMap;

public class TileGraphicFactory {
    private static final HashMap<String, Color> colors = new HashMap<>();

    public static Color getColor(String tileType) {
        Color color = colors.get(tileType);
        if (color == null) {
            color = switch (tileType) {
                case "forest"   -> Color.DARKGREEN;
                case "swamp"    -> Color.OLIVE;
                case "water"    -> Color.STEELBLUE;
                case "building" -> Color.GRAY;
                case "road"     -> Color.SANDYBROWN;
                default         -> Color.WHITE;
            };
            colors.put(tileType, color);
        }
        return color;
    }
}
