package observer.model;

import java.util.ArrayList;
import java.util.Random;

public class WeatherStation extends Thread {
    private int temperature;
    private final int MIN_TEMPERATURE = -20;
    private final int MAX_TEMPERATURE = 40;
    private Random random = new Random();
    private ArrayList<WeatherObserver> observers = new ArrayList<>();

    public WeatherStation() {
        this.temperature = MIN_TEMPERATURE + random.nextInt(MAX_TEMPERATURE - MIN_TEMPERATURE + 1);
    }

    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    public int getTemperature() {
        return temperature;
    }

    private void notifyObservers() {
        for (WeatherObserver obs: observers) {
            obs.update(temperature);
        }
    }

    public void run() {
        while(true) {
            int sleepTime = 1000 + random.nextInt(4001);
            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {}

            int change = random.nextBoolean() ? 1 : -1;
            int newTemp = temperature + change;
            if (newTemp >= MIN_TEMPERATURE && newTemp <= MAX_TEMPERATURE) {
                temperature = newTemp;
                notifyObservers();
            }
        }
    }
}
