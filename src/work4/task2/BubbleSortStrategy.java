package work4.task2;

/**
 * Реалізація алгоритму бульбашкового сортування.
 */
public class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("Виконується бульбашкове сортування (" +
                (ascending ? "за зростанням" : "за спаданням") + ")");

        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - i - 1; j++) {
                if ((ascending && data[j] > data[j + 1]) ||
                        (!ascending && data[j] < data[j + 1])) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }
}
