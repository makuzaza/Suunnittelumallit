package builder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select computer type:");
        System.out.println("1. Gaming");
        System.out.println("2. Office");

        int choice;
        while (true) {
            System.out.print("> ");
            choice = scanner.nextInt();
            if (choice == 1 || choice == 2) break;
            System.out.println("Please make a correct choice (1 or 2).");
        }

        ComputerBuilder builder;
        String label;

        if (choice == 1) {
            builder = new GamingComputerBuilder();
            label = "--- Gaming Computer ---";
        } else {
            builder = new OfficeComputerBuilder();
            label = "--- Office Computer ---";
        }

        ComputerDirector director = new ComputerDirector(builder);
        director.constructComputer();
        Computer computer = builder.getComputer();

        System.out.println(label);
        System.out.println(computer);

        scanner.close();
    }
}
