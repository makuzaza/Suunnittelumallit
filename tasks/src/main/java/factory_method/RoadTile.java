package factory_method;

public class RoadTile implements Tile {
    public char getCharacter() {
        return 'R';
    }
    public String getDescription() {
        return "Road";
    }
    public void action() {
        System.out.println("You walk along the road.");
    }
}
