package factory_method;

public abstract class Map {
    public abstract Tile createTile();
    public void display() {
        int rows = 5;
        int cols = 10;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(createTile().getCharacter() + " ");
            }
            System.out.println();
        }
    }
}
