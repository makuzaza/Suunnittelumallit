package factory_method;

import java.util.Random;

public class CityMap extends Map {
    private final Random random = new Random();

    @Override
    public Tile createTile() {
        int r = random.nextInt(3);
        return switch (r) {
            case 0 -> new RoadTile();
            case 1 -> new ForestTile();
            case 2 -> new BuildingTile();
            default -> new RoadTile();
        };
    }
}
