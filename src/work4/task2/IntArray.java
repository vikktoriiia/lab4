package work4.task2;

/**
 * Клас, який містить масив чисел і використовує різні стратегії сортування.
 */
public class IntArray {
    private int[] data;
    private SortStrategy strategy;

    public IntArray(int[] data) {
        this.data = data;
    }

    /**
     * Встановлює поточну стратегію сортування.
     */
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Виконує сортування за вибраною стратегією.
     */
    public void sort(boolean ascending) {
        if (strategy == null) {
            System.out.println("Стратегія не вибрана!");
            return;
        }
        strategy.sort(data, ascending);
    }

    /**
     * Виводить масив у консоль.
     */
    public void print() {
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
