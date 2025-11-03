package work4.task2;

/**
 * Інтерфейс стратегії сортування.
 * Визначає метод, який реалізують усі конкретні алгоритми.
 */
public interface SortStrategy {
    void sort(int[] data, boolean ascending);
}
