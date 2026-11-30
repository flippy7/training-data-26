import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Клас BasicDataOperationsUsingMap реалізує операції з колекціями типу Map для зберігання пар ключ-значення.
 *
 * <p>Ключ - record {@link Maple} з характеристиками клена, значення - назва парку.</p>
 *
 * <p>Операції, які виконуються для кожного типу Map:</p>
 * <ul>
 *   <li>пошук за ключем;</li>
 *   <li>пошук за значенням (сортування списку пар + binarySearch);</li>
 *   <li>виведення пар ключ-значення на консоль до і після сортування;</li>
 *   <li>сортування за ключами;</li>
 *   <li>визначення найменшого й найбільшого ключа;</li>
 *   <li>додавання пари ключ-значення;</li>
 *   <li>видалення за ключем;</li>
 *   <li>видалення за значенням.</li>
 * </ul>
 */
public class BasicDataOperationsUsingMap {
    private static final Maple KEY_TO_SEARCH_AND_DELETE = new Maple("Клен цукровий", "червоний");
    private static final Maple KEY_TO_ADD = new Maple("Клен сріблястий", "лимонний");

    private static final String VALUE_TO_SEARCH_AND_DELETE = "Софіївка";
    private static final String VALUE_TO_ADD = "Качанівка";

    /**
     * Компаратор для сортування Map.Entry за значеннями String (парком).
     * Використовує природний порядок рядків - String.compareTo().
     */
    private static final Comparator<Map.Entry<Maple, String>> CUSTOM_COMPARATOR = Map.Entry.comparingByValue();

    private LinkedHashMap<Maple, String> linkedHashMap;
    private TreeMap<Maple, String> treeMap;
    private boolean linkedHashMapSorted = false;

    /**
     * Record Maple зберігає характеристики клена: вид (species) і колір осіннього листя (autumnColor).
     *
     * <p>Record автоматично генерує:</p>
     * <ul>
     *   <li>приватні final поля species і autumnColor та канонічний конструктор;</li>
     *   <li>методи доступу species() і autumnColor();</li>
     *   <li>equals() і hashCode(), які враховують усі компоненти record (species і autumnColor).</li>
     * </ul>
     *
     * <p>Вручну реалізовано:</p>
     * <ul>
     *   <li>compareTo() - природний порядок: вид за спаданням, потім колір за зростанням;</li>
     *   <li>toString() - формат Maple{species='...', autumnColor='...'}, доповнений хеш-кодом.</li>
     * </ul>
     *
     * @param species вид клена, наприклад "Клен цукровий"
     * @param autumnColor колір осіннього листя
     */
    public record Maple(String species, String autumnColor) implements Comparable<Maple> {

        /**
         * Компактний конструктор перевіряє, що характеристики задані.
         * Завдяки цьому в compareTo() не потрібно окремо обробляти значення null.
         */
        public Maple {
            Objects.requireNonNull(species, "species не може бути null");
            Objects.requireNonNull(autumnColor, "autumnColor не може бути null");
        }

        /**
         * Порівнює цей клен з іншим для визначення природного порядку сортування.
         *
         * <p>Критерій порівняння: вид (species) за спаданням, а для однакових видів - колір (autumnColor) за зростанням.</p>
         *
         * <p>Метод використовується:</p>
         * <ul>
         *   <li>TreeMap - для автоматичного впорядкування ключів;</li>
         *   <li>Collections.sort() - для сортування списку ключів.</li>
         * </ul>
         *
         * <p>Метод узгоджений з equals(): compareTo() повертає 0 тоді й лише тоді,
         * коли species і autumnColor однакові, тобто коли equals() повертає true.</p>
         *
         * @param other клен для порівняння
         * @return від'ємне число, якщо цей клен іде раніше за other; 0, якщо вони рівні;
         *         додатне число, якщо цей клен іде пізніше за other
         */
        @Override
        public int compareTo(Maple other) {
            // Вид — за спаданням
            int speciesComparison = other.species.compareTo(this.species);
            if (speciesComparison != 0) {
                return speciesComparison;
            }

            // Якщо види однакові, колір — за зростанням
            return this.autumnColor.compareTo(other.autumnColor);
        }

        /**
         * Повертає рядкове представлення клена.
         * Хеш-код додано для наочного відображення хеш-коду ключа; порядок LinkedHashMap від нього не залежить.
         *
         * @return рядок у форматі Maple{species='...', autumnColor='...', hashCode=...}
         */
        @Override
        public String toString() {
            return "Maple{species='" + species + "', autumnColor='" + autumnColor + "', hashCode=" + hashCode() + "}";
        }
    }

    /**
     * Конструктор, який ініціалізує об'єкт готовими даними.
     *
     * @param linkedHashMap LinkedHashMap з початковими даними (ключ: Maple, значення: парк)
     * @param treeMap TreeMap з початковими даними (ключ: Maple, значення: парк)
     */
    BasicDataOperationsUsingMap(LinkedHashMap<Maple, String> linkedHashMap, TreeMap<Maple, String> treeMap) {
        this.linkedHashMap = linkedHashMap;
        this.treeMap = treeMap;
    }

    /**
     * Виконує комплекс операцій з LinkedHashMap і TreeMap: пошук, виведення, сортування, додавання, видалення.
     */
    public void executeDataOperations() {
        // Спочатку працюємо з LinkedHashMap
        System.out.println("========= Операції з LinkedHashMap =========");
        System.out.println("Початковий розмір LinkedHashMap: " + linkedHashMap.size());

        // Пошук до сортування
        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        printLinkedHashMap();
        sortLinkedHashMap();
        printLinkedHashMap();

        // Пошук після сортування
        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        addEntryToLinkedHashMap();

        removeByKeyFromLinkedHashMap();
        removeByValueFromLinkedHashMap();

        System.out.println("Кінцевий розмір LinkedHashMap: " + linkedHashMap.size());

        // Потім обробляємо TreeMap
        System.out.println("\n\n========= Операції з TreeMap =========");
        System.out.println("Початковий розмір TreeMap: " + treeMap.size());

        findByKeyInTreeMap();
        findByValueInTreeMap();
        findMinMaxKeyInTreeMap();

        printTreeMap();

        addEntryToTreeMap();

        removeByKeyFromTreeMap();
        removeByValueFromTreeMap();

        System.out.println("Кінцевий розмір TreeMap: " + treeMap.size());
    }

    // ===== Методи для LinkedHashMap =====

    /**
     * Виводить вміст LinkedHashMap.
     * LinkedHashMap зберігає порядок додавання пар; після сортування він збігається з порядком ключів.
     */
    private void printLinkedHashMap() {
        System.out.println("\n=== Пари ключ-значення в LinkedHashMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Maple, String> entry : linkedHashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в LinkedHashMap");
    }

    /**
     * Сортує ключі за Maple.compareTo() і додає пари в нову LinkedHashMap.
     * LinkedHashMap зберігає порядок додавання, тому після цього
     * пари виводяться у відсортованому порядку ключів.
     */
    private void sortLinkedHashMap() {

        long timeStart = System.nanoTime();

        // Створюємо список ключів і сортуємо за природним порядком Maple
        List<Maple> sortedKeys = new ArrayList<>(linkedHashMap.keySet());
        Collections.sort(sortedKeys);

        // Створюємо нову LinkedHashMap і додаємо пари у порядку відсортованих ключів
        LinkedHashMap<Maple, String> sortedLinkedHashMap = new LinkedHashMap<>();
        for (Maple key : sortedKeys) {
            sortedLinkedHashMap.put(key, linkedHashMap.get(key));
        }

        // Перезаписуємо оригінальну linkedHashMap
        linkedHashMap = sortedLinkedHashMap;
        linkedHashMapSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedHashMap за ключами");
    }

    /**
     * Здійснює пошук елемента за ключем в LinkedHashMap.
     * Використовує Maple.hashCode() для вибору кошика та Maple.equals() для порівняння ключів.
     */
    void findByKeyInLinkedHashMap() {
        long timeStart = System.nanoTime();

        boolean found = linkedHashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в LinkedHashMap");

        if (found) {
            String value = linkedHashMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Парк: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в LinkedHashMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в LinkedHashMap.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInLinkedHashMap() {
        long timeStart = System.nanoTime();

        // Створюємо список пар та сортуємо його за значеннями
        List<Map.Entry<Maple, String>> entries = new ArrayList<>(linkedHashMap.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        // Тимчасова пара для пошуку: ключ не потрібен, порівнюється лише значення
        Map.Entry<Maple, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в LinkedHashMap");

        if (position >= 0) {
            Map.Entry<Maple, String> foundEntry = entries.get(position);
            System.out.println("Парк '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Клен: " + foundEntry.getKey());
        } else {
            System.out.println("Парк '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в LinkedHashMap.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в LinkedHashMap.
     * До сортування використовує перебір ключів через Collections.min/max - O(n).
     * Після сортування бере перший і останній записи через firstEntry/lastEntry - O(1).
     */
    void findMinMaxKeyInLinkedHashMap() {
        if (linkedHashMap.isEmpty()) {
            System.out.println("LinkedHashMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Maple minKey;
        Maple maxKey;

        if (linkedHashMapSorted) {
            minKey = linkedHashMap.firstEntry().getKey();
            maxKey = linkedHashMap.lastEntry().getKey();
        } else {
            minKey = Collections.min(linkedHashMap.keySet());
            maxKey = Collections.max(linkedHashMap.keySet());
        }

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в LinkedHashMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до LinkedHashMap.
     */
    void addEntryToLinkedHashMap() {
        long timeStart = System.nanoTime();

        linkedHashMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        linkedHashMapSorted = false;

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до LinkedHashMap");

        System.out.println("Додано новий запис: клен='" + KEY_TO_ADD + "', парк='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з LinkedHashMap за ключем.
     */
    void removeByKeyFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        String removedValue = linkedHashMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з LinkedHashMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Парк був: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з LinkedHashMap за значенням.
     */
    void removeByValueFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        List<Maple> keysToRemove = new ArrayList<>();
        for (Map.Entry<Maple, String> entry : linkedHashMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Maple key : keysToRemove) {
            linkedHashMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з LinkedHashMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з парком '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    // ===== Методи для TreeMap =====

    /**
     * Виводить вміст TreeMap.
     * TreeMap завжди впорядкована за ключами (вид за спаданням, колір за зростанням).
     */
    private void printTreeMap() {
        System.out.println("\n=== Пари ключ-значення в TreeMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Maple, String> entry : treeMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в TreeMap");
    }

    /**
     * Здійснює пошук елемента за ключем в TreeMap.
     * Використовує Maple.compareTo() для навігації по червоно-чорному дереву.
     */
    void findByKeyInTreeMap() {
        long timeStart = System.nanoTime();

        boolean found = treeMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в TreeMap");

        if (found) {
            String value = treeMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Парк: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в TreeMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в TreeMap.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInTreeMap() {
        long timeStart = System.nanoTime();

        List<Map.Entry<Maple, String>> entries = new ArrayList<>(treeMap.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        Map.Entry<Maple, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в TreeMap");

        if (position >= 0) {
            Map.Entry<Maple, String> foundEntry = entries.get(position);
            System.out.println("Парк '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Клен: " + foundEntry.getKey());
        } else {
            System.out.println("Парк '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в TreeMap.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в TreeMap.
     * TreeMap реалізує SequencedMap (Java 21) і впорядкована за Maple.compareTo(),
     * тому перший і останній записи - це найменший і найбільший ключі; перебір не потрібен.
     */
    void findMinMaxKeyInTreeMap() {
        if (treeMap.isEmpty()) {
            System.out.println("TreeMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Maple minKey = treeMap.firstEntry().getKey();
        Maple maxKey = treeMap.lastEntry().getKey();

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в TreeMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до TreeMap.
     */
    void addEntryToTreeMap() {
        long timeStart = System.nanoTime();

        treeMap.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до TreeMap");

        System.out.println("Додано новий запис: клен='" + KEY_TO_ADD + "', парк='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з TreeMap за ключем.
     */
    void removeByKeyFromTreeMap() {
        long timeStart = System.nanoTime();

        String removedValue = treeMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з TreeMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Парк був: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з TreeMap за значенням.
     */
    void removeByValueFromTreeMap() {
        long timeStart = System.nanoTime();

        List<Maple> keysToRemove = new ArrayList<>();
        for (Map.Entry<Maple, String> entry : treeMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Maple key : keysToRemove) {
            treeMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з TreeMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з парком '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    /**
     * Головний метод для запуску програми.
     */
    public static void main(String[] args) {
        // Початкові дані (ключ: Maple, значення: парк).
        // Map.of() створює незмінну Map, тому з неї створюються копії, які можна змінювати.
        Map<Maple, String> maples = Map.of(
            new Maple("Клен гостролистий", "жовтий"), "Софіївка",
            new Maple("Клен цукровий", "червоний"), "Тростянець",
            new Maple("Клен віялоподібний", "багряний"), "Олександрія",
            new Maple("Клен гостролистий", "помаранчевий"), "Феофанія",
            new Maple("Клен татарський", "червоний"), "Софіївка",
            new Maple("Клен польовий", "золотистий"), "Шевченківський гай",
            new Maple("Клен цукровий", "помаранчевий"), "Сокиринський парк",
            new Maple("Клен ясенолистий", "жовтий"), "Парк Перемоги",
            new Maple("Клен несправжньоплатановий", "бурий"), "Качанівка",
            new Maple("Клен віялоподібний", "пурпуровий"), "Ботанічний сад імені Фоміна"
        );

        LinkedHashMap<Maple, String> linkedHashMap = new LinkedHashMap<>(maples);
        TreeMap<Maple, String> treeMap = new TreeMap<>(maples);

        // Створюємо об'єкт і виконуємо операції
        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(linkedHashMap, treeMap);
        operations.executeDataOperations();
    }
}
