package prototype;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Recommendation> recommendations = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        recommendations.add(new Recommendation("Teenagers",
                new Book("The Hunger Games", "Suzanne Collins", "Dystopian"),
                new Book("Harry Potter", "J.K. Rowling", "Fantasy")));

        recommendations.add(new Recommendation("Science Enthusiasts",
                new Book("A Brief History of Time", "Stephen Hawking", "Science"),
                new Book("The Selfish Gene", "Richard Dawkins", "Science")));

        boolean running = true;
        while (running) {
            System.out.println("\n=== Book Recommendation System ===");
            System.out.println("1. View all recommendations");
            System.out.println("2. Clone and modify a recommendation");
            System.out.println("3. Create new recommendation");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewAll();
                case "2" -> cloneAndModify();
                case "3" -> createNew();
                case "4" -> running = false;
                default  -> System.out.println("Invalid option.");
            }
        }
    }

    private static void viewAll() {
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + recommendations.get(i));
        }
    }

    private static void cloneAndModify() {
        viewAll();
        System.out.print("Pick a recommendation to clone: ");
        int i = Integer.parseInt(scanner.nextLine().trim()) - 1;

        Recommendation cloned = recommendations.get(i).clone();

        System.out.print("New target audience: ");
        cloned.setTargetAudience(scanner.nextLine().trim());

        System.out.print("Add a book? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Title: ");   String title  = scanner.nextLine().trim();
            System.out.print("Author: ");  String author = scanner.nextLine().trim();
            System.out.print("Genre: ");   String genre  = scanner.nextLine().trim();
            cloned.addBook(new Book(title, author, genre));
        }

        recommendations.add(cloned);
        System.out.println("Saved: " + cloned.getTargetAudience());
    }

    private static void createNew() {
        System.out.print("Target audience: ");
        Recommendation rec = new Recommendation(scanner.nextLine().trim());

        System.out.print("How many books? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            System.out.print("Title: ");   String title  = scanner.nextLine().trim();
            System.out.print("Author: ");  String author = scanner.nextLine().trim();
            System.out.print("Genre: ");   String genre  = scanner.nextLine().trim();
            rec.addBook(new Book(title, author, genre));
        }

        recommendations.add(rec);
        System.out.println("Saved: " + rec.getTargetAudience());
    }
}
