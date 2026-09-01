package factory_method;

public class Game {

    public static Map createMap(String type) {
        if (type.equals("city")) return new CityMap();
        else return new WildernessMap();
    }

    public static void main(String[] args) {
        Map map = createMap("city"); // or "city"
        map.display();
    }
}