package flyweight;

public class SwampTile  implements Tile {
    @Override
    public char getCharacter() {
        return 'S';
    }
    @Override
    public String getType() {
        return "swamp";
    }
    @Override
    public void action() {
        System.out.println("You are in the swamp.");
    }
}
