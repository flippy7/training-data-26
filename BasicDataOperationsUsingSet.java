import java.time.MonthDay;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною LinkedHashSet для MonthDay.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataAnalysis()} - Запускає аналіз даних.</li>
 *   <li>{@link #findInSet()} - Пошук значення в множині MonthDay.</li>
 *   <li>{@link #locateMinMaxInSet()} - Знаходить мінімальне і максимальне значення в множині.</li>
 *   <li>{@link #analyzeDuplicates()} - Порівнює кількість вхідних значень і елементів множини.</li>
 * </ul>
 */
public class BasicDataOperationsUsingSet {
    MonthDay dateTimeValueToSearch;
    int sourceValueCount;
    Set<MonthDay> dateTimeSet = new LinkedHashSet<>();

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param dateTimeValueToSearch Значення для пошуку
     * @param dateTimeArray Масив MonthDay
     */
    BasicDataOperationsUsingSet(MonthDay dateTimeValueToSearch, MonthDay[] dateTimeArray) {
        this.dateTimeValueToSearch = dateTimeValueToSearch;
        this.sourceValueCount = dateTimeArray.length;
        this.dateTimeSet = new LinkedHashSet<>(Arrays.asList(dateTimeArray));
    }

    /**
     * Запускає комплексний аналіз даних з використанням множини LinkedHashSet.
     *
     * Метод виконує пошук, визначення граничних значень і аналіз повторів у множині MonthDay.
     */
    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        // зберігаємо до файлу відсортовані унікальні значення з LinkedHashSet (без повторів)
        MonthDay[] sortedSetValues = dateTimeSet.toArray(new MonthDay[0]);
        Arrays.sort(sortedSetValues);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    /**
     * Здійснює пошук конкретного значення в множині дати та часу.
     */
    private void findInSet() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + dateTimeValueToSearch + "' в LinkedHashSet<MonthDay>";
        long timeStart = System.nanoTime();

        // LinkedHashSet не перебирає елементи. contains() обчислює hashCode() шуканої дати,
        // за ним одразу визначає «кошик» (bucket) внутрішньої хеш-таблиці і через equals()
        // порівнює лише ті кілька елементів, що потрапили в цей кошик.
        // У середньому це O(1) незалежно від кількості елементів.
        boolean elementExists = this.dateTimeSet.contains(dateTimeValueToSearch);

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' знайдено в LinkedHashSet");
        } else {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' відсутній в LinkedHashSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині MonthDay.
     */
    private void locateMinMaxInSet() {
        if (dateTimeSet == null || dateTimeSet.isEmpty()) {
            System.out.println("LinkedHashSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        // LinkedHashSet розкладає елементи за хеш-кодами, а не за порядком дат, тому найменша
        // і найбільша дати можуть лежати будь-де. Collections.min() і Collections.max()
        // обходять усю множину ітератором і порівнюють елементи через compareTo(); кожен виклик O(n).
        MonthDay minValue = Collections.min(dateTimeSet);
        MonthDay maxValue = Collections.max(dateTimeSet);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної дати в LinkedHashSet<MonthDay>");

        System.out.println("Найменше значення в LinkedHashSet: " + minValue);
        System.out.println("Найбільше значення в LinkedHashSet: " + maxValue);
    }

    /**
     * Порівнює кількість вхідних значень і елементів множини: різниця — це відкинуті повтори.
     */
    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в LinkedHashSet: " + dateTimeSet.size());
        System.out.println("Повторних входжень, вiдкинутих LinkedHashSet: " + (sourceValueCount - dateTimeSet.size()));
    }
}
