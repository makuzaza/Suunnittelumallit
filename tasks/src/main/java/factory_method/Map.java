package factory_method;

public abstract class Map {
    public abstract Tile createTile();
    public void display() {
        Tile tile = createTile();
        System.out.println("Tile: " + tile.getCharacter() + " - " + tile.getDescription());
        tile.action();
    }
}
