package state;

import java.util.Scanner;

public class GameCharacter {
    private static Scanner scanner = new Scanner(System.in);
    private String name;
    private int experiencePoints;
    private int healthPoints;
    private CharacterState state;

    public GameCharacter(String name) {
        this.name = name;
        this.experiencePoints = 0;
        this.healthPoints = 100;
        this.state = new NoviceState(this);
    }

    public void operate() {
        while (true) {
            System.out.println("\n=== CHARACTER STATUS ===");
            System.out.println("Name:  " + name);
            System.out.println("Level: " + state.getLevelName());
            System.out.println("XP:    " + experiencePoints);
            System.out.println("HP:    " + healthPoints);
            state.action();
        }
    }

    public int readUserChoice(String[] options) {
        System.out.println("\nSelect an action:");
        for (int i = 1; i <= options.length; i++) {
            System.out.println(i + ". " + options[i - 1]);
        }
        return scanner.nextInt();
    }

    public String getName() { return name; }
    public int getExperiencePoints() { return experiencePoints; }
    public int getHealthPoints() { return healthPoints; }
    public CharacterState getState() { return state; }

    public void addExperiencePoints(int amount) { experiencePoints += amount; }
    public void addHealthPoints(int amount) { healthPoints += amount; }
    public void reduceHealthPoints(int amount) { healthPoints -= amount; }

    public void changeState(CharacterState newState) {
        this.state = newState;
    }

    public void train() { state.train(); }
    public void meditate() { state.meditate(); }
    public void fight() { state.fight(); }
}
