package work4.task1;

/**
 * Ітератор із фільтрацією.
 * Дозволяє проходити лише ті рядки, що відповідають певній умові.
 */
public class FilteredIterator implements Iterator {
    private String[] items;
    private int index = 0;
    private Filter filter;

    /**
     * Інтерфейс фільтра для задання умови відбору рядків.
     */
    public interface Filter {
        boolean match(String str);
    }

    public FilteredIterator(String[] items, Filter filter) {
        this.items = items;
        this.filter = filter;
        moveToNextValid();
    }

    @Override
    public boolean hasNext() {
        return index < items.length;
    }

    @Override
    public String next() {
        String current = items[index++];
        moveToNextValid();
        return current;
    }

    /**
     * Пропускає всі рядки, які не підходять під умову фільтра.
     */
    private void moveToNextValid() {
        while (index < items.length && !filter.match(items[index])) {
            index++;
        }
    }
}
