package strategy;

import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[] small = generateArray(30);
        int[] large = generateArray(100000);

        Sorter sorter = new Sorter(new BubbleSortStrategy());

        test("Bubble Sort", sorter, small);
        test("Bubble Sort", sorter, large);

        sorter.setStrategy(new QuickSortStrategy());
        test("Quick Sort", sorter, small);
        test("Quick Sort", sorter, large);

        sorter.setStrategy(new CycleSortStrategy());
        test("Cycle Sort", sorter, small);
        test("Cycle Sort", sorter, large);
    }

    private static int[] generateArray(int size) {
        Random r = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++)
            arr[i] = r.nextInt(100000);
        return arr;
    }

    private static void test(String name, Sorter sorter, int[] original) {
        int[] arr = original.clone();

        long start = System.nanoTime();
        sorter.sort(arr);
        long end = System.nanoTime();

        long timeMs = (end - start) / 1_000_000;

        System.out.println(name + " took: " + timeMs + " ms");
    }
}
