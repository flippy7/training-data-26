import java.time.MonthDay;
import java.util.Queue;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з колекціями типу Queue для MonthDay.
 *
 * <p>Основні функції класу:</p>
 * <ul>
 *   <li>{@link #runDataProcessing()} - Запускає комплекс операцій з даними.</li>
 *   <li>{@link #findInQueue()} - Пошук значення в черзі MonthDay.</li>
 *   <li>{@link #locateMinMaxInQueue()} - Знаходить граничні значення в черзі.</li>
 *   <li>{@link #performQueueOperations()} - Виконує операції peek і poll з чергою.</li>
 * </ul>
 *
 */
public class BasicDataOperationsUsingQueue {
    private MonthDay dateTimeValueToSearch;
    private Queue<MonthDay> dateTimeQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param dateTimeValueToSearch Значення для пошуку
     * @param dateTimeArray Масив MonthDay
     */
    BasicDataOperationsUsingQueue(MonthDay dateTimeValueToSearch, MonthDay[] dateTimeArray) {
        this.dateTimeValueToSearch = dateTimeValueToSearch;
        this.dateTimeQueue = new ConcurrentLinkedQueue<>(Arrays.asList(dateTimeArray));
    }

    /**
     * Запускає комплексну обробку даних з використанням черги.
     *
     * Метод виконує пошук і визначення граничних значень у черзі MonthDay,
     * а потім операції peek і poll.
     */
    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        // зберігаємо до файлу відсортовані значення з ConcurrentLinkedQueue (з повторами);
        // порядок обходу черги не є відсортованим, тому сортуємо копію її вмісту
        MonthDay[] sortedQueueValues = dateTimeQueue.stream()
                .sorted()
                .toArray(MonthDay[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        // Вилучення виконуємо після пошуку і запису файлу, щоб вони працювали з повним складом черги.
        performQueueOperations();
    }

    /**
     * Здійснює пошук конкретного значення в черзі дати та часу.
     */
    private void findInQueue() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + dateTimeValueToSearch + "' в ConcurrentLinkedQueue<MonthDay>";
        // вимірюємо час пошуку в черзі
        long timeStart = System.nanoTime();

        // ConcurrentLinkedQueue зберігає порядок FIFO. Потік шукає перший збіг за O(n).
        boolean elementExists = dateTimeQueue.stream()
                .anyMatch(value -> value.equals(dateTimeValueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі MonthDay.
     */
    private void locateMinMaxInQueue() {
        if (dateTimeQueue == null || dateTimeQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // відстежуємо час пошуку граничних значень
        long timeStart = System.nanoTime();

        // Черга не відсортована за датами: min() і max() переглядають усі значення.
        MonthDay minValue = dateTimeQueue.stream().min(MonthDay::compareTo).orElseThrow();
        MonthDay maxValue = dateTimeQueue.stream().max(MonthDay::compareTo).orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної дати в ConcurrentLinkedQueue<MonthDay>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою MonthDay.
     */
    private void performQueueOperations() {
        if (dateTimeQueue == null || dateTimeQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // peek() повертає перший елемент FIFO-черги без видалення.
        MonthDay headElement = dateTimeQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        // poll() видаляє перший елемент FIFO-черги; наступний стає головним.
        headElement = dateTimeQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = dateTimeQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
