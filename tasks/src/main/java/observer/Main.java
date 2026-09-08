package observer;

import observer.model.ConsoleObserver;
import observer.model.WeatherStation;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        ConsoleObserver obs1 = new ConsoleObserver("Observer A");
        ConsoleObserver obs2 = new ConsoleObserver("Observer B");
        ConsoleObserver obs3 = new ConsoleObserver("Observer C");
        weatherStation.addObserver(obs1);
        weatherStation.addObserver(obs2);
        weatherStation.addObserver(obs3);
        weatherStation.start();

        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Removing Observer B...");
        weatherStation.removeObserver(obs2);
    }
}
