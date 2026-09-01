package factory_method;

public class SwampTile  implements Tile {
    @Override
    public char getCharacter() {
        return 'S';
    }
    @Override
    public String getType() {
        return "Swamp";
    }
    @Override
    public void action() {
        System.out.println("You are in the swamp.");
    }
}
