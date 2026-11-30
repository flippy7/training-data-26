import java.time.MonthDay;
import java.util.Vector;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з колекціями типу Vector для даних MonthDay.
 * 
 * <p>Методи класу:</p>
 * <ul>
   *   <li>{@link #executeDataOperations(int)} - Виконує комплекс операцій з даними.</li>
 *   <li>{@link #performArraySorting()} - Упорядковує масив елементів MonthDay.</li>
 *   <li>{@link #findInArray()} - Здійснює пошук елемента в масиві MonthDay.</li>
 *   <li>{@link #locateMinMaxInArray()} - Визначає найменше і найбільше значення в масиві.</li>
 *   <li>{@link #sortList()} - Сортує колекцію List з MonthDay.</li>
 *   <li>{@link #findInList()} - Пошук конкретного значення в списку.</li>
 *   <li>{@link #locateMinMaxInList()} - Пошук мінімального і максимального значення в списку.</li>
 * </ul>
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private MonthDay dateTimeValueToSearch;
    private MonthDay[] dateTimeArray;
    private List<MonthDay> dateTimeList;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * 
     * @param dateTimeValueToSearch Значення для пошуку
     * @param dateTimeArray Масив MonthDay
     */
    BasicDataOperationsUsingList(MonthDay dateTimeValueToSearch, MonthDay[] dateTimeArray) {
        this.dateTimeValueToSearch = dateTimeValueToSearch;
        this.dateTimeArray = dateTimeArray.clone();
        this.dateTimeList = new Vector<>(Arrays.asList(dateTimeArray));
    }
    
    /**
     * Виконує комплексні операції з структурами даних.
     * 
     * Метод завантажує масив і список об'єктів MonthDay, 
     * здійснює сортування та пошукові операції.
     */
    public void executeDataOperations(int month) {
        // спочатку працюємо з колекцією List
        System.out.println("List: до сортування");
        analyzeCondition(dateTimeList, listSorted, month);
        findInList();
        locateMinMaxInList();
        
        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(dateTimeList, listSorted, month);
        
        findInList();
        locateMinMaxInList();

        // потім обробляємо масив дати та часу
        System.out.println("Масив: до сортування");
        analyzeCondition(dateTimeArray, arraySorted, month);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(dateTimeArray, arraySorted, month);
        
        findInArray();
        locateMinMaxInArray();

        // зберігаємо до окремого файлу відсортований вміст Vector
        DataFileHandler.writeArrayToFile(dateTimeList.toArray(new MonthDay[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    /**
     * Упорядковує масив об'єктів MonthDay за зростанням.
     * Фіксує та виводить тривалість операції сортування в наносекундах.
     */
    void performArraySorting() {
        long timeStart = System.nanoTime();

        dateTimeArray = Arrays.stream(dateTimeArray).sorted().toArray(MonthDay[]::new);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву MonthDay[]");
    }

    /**
     * Здійснює пошук конкретного значення в масиві дати та часу.
     */
    void findInArray() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + dateTimeValueToSearch + "' в масивi MonthDay[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (arraySorted) {
            position = Arrays.binarySearch(dateTimeArray, dateTimeValueToSearch);
        } else {
            position = IntStream.range(0, dateTimeArray.length)
                    .filter(i -> dateTimeArray[i].compareTo(dateTimeValueToSearch) == 0)
                    .findFirst()
                    .orElse(-1);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві дати та часу.
     */
    void locateMinMaxInArray() {
        if (dateTimeArray == null || dateTimeArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної дати в масивi MonthDay[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        MonthDay minValue = dateTimeArray[0];
        MonthDay maxValue = dateTimeArray[0];

        if (arraySorted) {
            // у відсортованому масиві граничні значення лежать на його кінцях
            maxValue = dateTimeArray[dateTimeArray.length - 1];
        } else {
            minValue = Arrays.stream(dateTimeArray).min(MonthDay::compareTo).orElseThrow();
            maxValue = Arrays.stream(dateTimeArray).max(MonthDay::compareTo).orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Шукає конкретне значення дати та часу в колекції Vector.
     */
    void findInList() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + dateTimeValueToSearch + "' в Vector<MonthDay>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (listSorted) {
            position = Collections.binarySearch(dateTimeList, dateTimeValueToSearch);
        } else {
            int index = (int) dateTimeList.stream()
                    .takeWhile(value -> value.compareTo(dateTimeValueToSearch) != 0)
                    .count();
            position = index < dateTimeList.size() ? index : -1;
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' знайдено в Vector за позицією: " + position);
        } else {
            System.out.println("Елемент '" + dateTimeValueToSearch + "' відсутній в Vector.");
        }
    }

    /**
     * Визначає найменше і найбільше значення в колекції Vector з датами.
     */
    void locateMinMaxInList() {
        if (dateTimeList == null || dateTimeList.isEmpty()) {
            System.out.println("Колекція Vector є пустою або не ініціалізованою.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної дати в Vector<MonthDay>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        MonthDay minValue;
        MonthDay maxValue;

        if (listSorted) {
            // у відсортованому списку граничні значення лежать на його кінцях
            minValue = dateTimeList.get(0);
            maxValue = dateTimeList.get(dateTimeList.size() - 1);
        } else {
            minValue = dateTimeList.stream().min(MonthDay::compareTo).orElseThrow();
            maxValue = dateTimeList.stream().max(MonthDay::compareTo).orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    /**
     * Упорядковує колекцію List з об'єктами MonthDay за зростанням.
     * Відстежує та виводить час виконання операції сортування.
     */
    void sortList() {
        long timeStart = System.nanoTime();

        dateTimeList = dateTimeList.stream()
                .sorted()
                .collect(Collectors.toCollection(Vector::new));
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування Vector<MonthDay>");
    }

    /** Вибирає дати заданого місяця з масиву, зберігаючи повтори. */
    public int analyzeCondition(MonthDay[] values, boolean sorted, int month) {
        MonthDay lower = MonthDay.of(month, 1);
        MonthDay upper = MonthDay.of(month, java.time.Month.of(month).length(true));
        String conditionDescription = "дати місяця " + month;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: масив MonthDay[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        MonthDay[] matches;
        if (sorted) {
            // Пропускаємо дати до початку місяця та зупиняємося після його кінця.
            matches = Arrays.stream(values)
                    .dropWhile(value -> value.isBefore(lower))
                    .takeWhile(value -> !value.isAfter(upper))
                    .toArray(MonthDay[]::new);
        } else {
            matches = Arrays.stream(values)
                    .filter(value -> value.getMonthValue() == month)
                    .toArray(MonthDay[]::new);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        Arrays.stream(matches).forEach(System.out::println);
        System.out.println("У масиві знайдено " + matches.length + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return matches.length;
    }

    /** Вибирає дати заданого місяця зі списку, зберігаючи повтори. */
    public int analyzeCondition(List<MonthDay> values, boolean sorted, int month) {
        MonthDay lower = MonthDay.of(month, 1);
        MonthDay upper = MonthDay.of(month, java.time.Month.of(month).length(true));
        String conditionDescription = "дати місяця " + month;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: Vector<MonthDay>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        List<MonthDay> matches;
        if (sorted) {
            matches = values.stream()
                    .dropWhile(value -> value.isBefore(lower))
                    .takeWhile(value -> !value.isAfter(upper))
                    .toList();
        } else {
            matches = values.stream()
                    .filter(value -> value.getMonthValue() == month)
                    .toList();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        matches.forEach(System.out::println);
        System.out.println("У List знайдено " + matches.size() + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return matches.size();
    }
}
