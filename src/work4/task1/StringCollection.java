package work4.task1;

/**
 * Клас, який представляє колекцію рядків і надає методи для створення ітераторів.
 */
public class StringCollection {
    private String[] items;

    public StringCollection(String[] items) {
        this.items = items;
    }

    /**
     * Створює звичайний ітератор для обходу всіх рядків.
     */
    public Iterator createIterator() {
        return new StringIterator(items);
    }

    /**
     * Створює ітератор із фільтрацією.
     * @param filter умова для вибору рядків
     */
    public Iterator createFilteredIterator(FilteredIterator.Filter filter) {
        return new FilteredIterator(items, filter);
    }
}