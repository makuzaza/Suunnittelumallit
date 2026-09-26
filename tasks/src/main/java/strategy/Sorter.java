package strategy;

public class Sorter {
    private SortStrategy strategy;

    public Sorter(SortStrategy sortStrategy) {
        this.strategy = sortStrategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sort(int[] arr) {
        strategy.sort(arr);
    }
}
