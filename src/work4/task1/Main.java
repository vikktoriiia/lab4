package work4.task1;

/**
 * Демонстрація роботи шаблону Iterator.
 */
public class Main {
    public static void main(String[] args) {
        String[] data = {"apple", "banana", "avocado", "orange", "apricot"};
        StringCollection collection = new StringCollection(data);

        System.out.println("=== Звичайний обхід ===");
        Iterator it = collection.createIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("\n=== Обхід лише рядків, що починаються на 'a' ===");
        Iterator filtered = collection.createFilteredIterator(str -> str.startsWith("a"));
        while (filtered.hasNext()) {
            System.out.println(filtered.next());
        }
    }
}
