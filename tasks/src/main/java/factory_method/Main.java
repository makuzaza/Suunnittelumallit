package factory_method;

import factory_method.CityMap;

public class Main {
    public static void main(String[] args) {
        Game game = new Game(new CityMap());
        game.play();
    }
}
