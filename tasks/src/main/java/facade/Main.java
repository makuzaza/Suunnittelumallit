package facade;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        ApiFacade api = new ApiFacade();

        // Chuck Norris joke
        try {
            String joke = api.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "value");
            System.out.println("Chuck Norris joke: " + joke);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Exchange rates – base currency
        try {
            String base = api.getAttributeValueFromJson("https://api.fxratesapi.com/latest", "base");
            System.out.println("Base currency: " + base);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Error demo: invalid URL → IOException
        try {
            api.getAttributeValueFromJson("not-a-url", "value");
        } catch (IOException e) {
            System.out.println("IOException caught (bad URL): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException caught: " + e.getMessage());
        }

        // Error demo: attribute not found → IllegalArgumentException
        try {
            api.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "nonexistent");
        } catch (IOException e) {
            System.out.println("IOException caught: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException caught (missing attribute): " + e.getMessage());
        }
    }
}
