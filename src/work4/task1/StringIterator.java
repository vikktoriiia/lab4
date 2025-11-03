package work4.task1;

/**
 * Звичайний ітератор для послідовного обходу всіх рядків у колекції.
 */
public class StringIterator implements Iterator {
    private String[] items;
    private int index = 0;

    public StringIterator(String[] items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return index < items.length;
    }

    @Override
    public String next() {
        return items[index++];
    }
}