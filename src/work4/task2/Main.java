package work4.task2;

/**
 * Демонстрація роботи шаблону Strategy.
 */
public class Main {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 9, 1, 7};

        IntArray array = new IntArray(numbers);

        // 1. Бульбашкове сортування за зростанням
        array.setStrategy(new BubbleSortStrategy());
        array.sort(true);
        array.print();

        // 2. Сортування вибором за спаданням
        array.setStrategy(new SelectionSortStrategy());
        array.sort(false);
        array.print();

        // 3. Швидке сортування за зростанням
        array.setStrategy(new QuickSortStrategy());
        array.sort(true);
        array.print();
    }
}
