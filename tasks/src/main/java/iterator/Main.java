package iterator;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Sequence sequence = new FibonacciSequence();
        Iterator<Integer> iterator = sequence.iterator();

        int count = 0;
        while (iterator.hasNext() && count < 10) {
            System.out.println(iterator.next());
            count++;
        }
    }
}
