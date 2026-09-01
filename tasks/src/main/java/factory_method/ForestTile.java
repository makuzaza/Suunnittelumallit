package factory_method;

public class ForestTile implements Tile {
    @Override
    public char getCharacter() {
        return 'F';
    }
    @Override
    public String getType() {
        return "Forest";
    }
    @Override
    public void action() {
        System.out.println("You are in the forest.");
    }
}
