package work4.task2;

/**
 * Реалізація алгоритму швидкого сортування.
 */
public class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("Виконується швидке сортування (" +
                (ascending ? "за зростанням" : "за спаданням") + ")");
        quickSort(data, 0, data.length - 1, ascending);
    }

    private void quickSort(int[] arr, int low, int high, boolean asc) {
        if (low < high) {
            int p = partition(arr, low, high, asc);
            quickSort(arr, low, p - 1, asc);
            quickSort(arr, p + 1, high, asc);
        }
    }

    private int partition(int[] arr, int low, int high, boolean asc) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if ((asc && arr[j] < pivot) || (!asc && arr[j] > pivot)) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
