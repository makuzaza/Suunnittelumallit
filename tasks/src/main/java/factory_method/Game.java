package factory_method;

import java.util.Scanner;

public class Game {

    private final Map map;

    public Game(Map map) {
        this.map = map;
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Press ENTER to explore tiles, 'q' to quit.");

        while (true) {
            String input = sc.nextLine();
            if (input.equals("q")) break;

            map.display();
        }
    }
}
