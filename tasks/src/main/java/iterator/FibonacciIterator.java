package iterator;

import java.util.Iterator;

// prev and current are here so two iterators never share state and always start from 1, 1.
public class FibonacciIterator implements Iterator<Integer> {

    private int prev = 0;
    private int current = 1;

    @Override
    public boolean hasNext() {
        return true; // always returns true because the sequence is infinite
    }

    @Override
    public Integer next() {
        int value = current;
        int next = prev + current;
        prev = current;
        current = next;
        return value;
    }
}
