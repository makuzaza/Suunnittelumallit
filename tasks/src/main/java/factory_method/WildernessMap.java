package factory_method;

import java.util.Random;

public class WildernessMap extends Map {
    private final Random random = new Random();

    @Override
    public Tile createTile() {
        int r = random.nextInt(3);
        return switch (r) {
            case 0 -> new SwampTile();
            case 1 -> new WaterTile();
            case 2 -> new ForestTile();
            default -> new ForestTile();
        };
    }
}
