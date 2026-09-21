package template;

import java.util.Random;

public class DiceGame extends Game {

    private int[] scores;
    private int roundsPlayed = 0;
    private final int ROLLS_PER_PLAYER = 3;
    private int totalTurns;
    private Random random = new Random();

    @Override
    public void initializeGame(int numberOfPlayers) {
        scores = new int[numberOfPlayers];
        totalTurns = numberOfPlayers * ROLLS_PER_PLAYER;
        System.out.println("Starting Dice Game with " + numberOfPlayers + " players!");
        System.out.println("Each player will roll " + ROLLS_PER_PLAYER + " times.\n");
    }

    @Override
    public boolean endOfGame() {
        return roundsPlayed >= totalTurns;
    }

    @Override
    public void playSingleTurn(int player) {
        int roll = random.nextInt(6) + 1;
        scores[player] += roll;
        roundsPlayed++;

        System.out.println("Turn " + roundsPlayed +
                ": Player " + (player + 1) + " rolled " + roll);
    }

    @Override
    public void displayWinner() {
        int best = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[best]) best = i;
        }
        System.out.println("\nGame over!");
        System.out.println("Final scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Player " + (i + 1) + ": " + scores[i]);
        }

        int tieCount = 0;
        String tied = "";
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == scores[best]) { tieCount++; tied += "Player " + (i + 1) + " "; }
        }
        if (tieCount > 1) {
            System.out.println("It's a tie between: " + tied.trim());
        } else {
            System.out.println("Winner is Player " + (best + 1) + " with score " + scores[best]);
        }
    }
}
