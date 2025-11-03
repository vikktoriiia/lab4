package work4.task2;

/**
 * Реалізація алгоритму сортування вибором.
 */
public class SelectionSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("Виконується сортування вибором (" +
                (ascending ? "за зростанням" : "за спаданням") + ")");

        for (int i = 0; i < data.length - 1; i++) {
            int idx = i;
            for (int j = i + 1; j < data.length; j++) {
                if ((ascending && data[j] < data[idx]) ||
                        (!ascending && data[j] > data[idx])) {
                    idx = j;
                }
            }
            int temp = data[i];
            data[i] = data[idx];
            data[idx] = temp;
        }
    }
}
