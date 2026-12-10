import java.time.MonthDay;
import java.time.Month;
import java.util.ArrayList;
import java.util.Vector;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з колекціями типу Vector для даних MonthDay.
 * 
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataOperations()} - Виконує комплекс операцій з даними.</li>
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

        Arrays.sort(dateTimeArray);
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
            for (int i = 0; i < dateTimeArray.length; i++) {
                if (dateTimeArray[i].compareTo(dateTimeValueToSearch) == 0) {
                    position = i;
                    break;
                }
            }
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
            for (MonthDay currentDateTime : dateTimeArray) {
                if (currentDateTime.isBefore(minValue)) {
                    minValue = currentDateTime;
                }
                if (currentDateTime.isAfter(maxValue)) {
                    maxValue = currentDateTime;
                }
            }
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
            int index = 0;
            for (MonthDay value : dateTimeList) {
                if (value.compareTo(dateTimeValueToSearch) == 0) {
                    position = index;
                    break;
                }
                index++;
            }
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
            minValue = Collections.min(dateTimeList);
            maxValue = Collections.max(dateTimeList);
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

        Collections.sort(dateTimeList);
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування Vector<MonthDay>");
    }

    // BEGIN CONDITION
    /** У відсортованому масиві дати одного місяця утворюють суцільний проміжок. */
    public int analyzeCondition(MonthDay[] values, boolean sorted, int month) {
        MonthDay lower = MonthDay.of(month, 1);
        MonthDay upper = MonthDay.of(month, Month.of(month).maxLength());
        String operation = selectionOperation("масив MonthDay[]", sorted, month);

        if (sorted) {
            long timeStart = System.nanoTime();
            int from = Arrays.binarySearch(values, lower);
            int to = Arrays.binarySearch(values, upper);
            boolean found = from >= 0 && to >= 0;
            if (found) {
                while (from > 0 && values[from - 1].compareTo(lower) == 0) from--;
                while (to + 1 < values.length && values[to + 1].compareTo(upper) == 0) to++;
                PerformanceTracker.displayOperationTime(timeStart, operation);
                MonthDay[] matches = Arrays.copyOfRange(values, from, to + 1);
                System.out.println("Межі вибірки знайдено методом Arrays.binarySearch()");
                return saveSelection(matches, "array", true, month);
            }
        }

        // Якщо межі відсутні або дані ще не відсортовані, перевіряємо всі дати.
        MonthDay[] buffer = new MonthDay[values.length];
        int count = 0;
        long timeStart = System.nanoTime();
        for (MonthDay value : values) {
            if (value.getMonthValue() == month) buffer[count++] = value;
        }
        PerformanceTracker.displayOperationTime(timeStart, operation);
        MonthDay[] matches = Arrays.copyOf(buffer, count);
        System.out.println("Переглянуто елементів: " + values.length);
        return saveSelection(matches, "array", sorted, month);
    }

    /** Відсортований Vector дозволяє шукати межі за індексами. */
    public int analyzeCondition(List<MonthDay> values, boolean sorted, int month) {
        MonthDay lower = MonthDay.of(month, 1);
        MonthDay upper = MonthDay.of(month, Month.of(month).maxLength());
        String operation = selectionOperation("Vector<MonthDay>", sorted, month);
        List<MonthDay> matches;

        if (sorted) {
            long timeStart = System.nanoTime();
            int from = Collections.binarySearch(values, lower);
            int to = Collections.binarySearch(values, upper);
            boolean found = from >= 0 && to >= 0;
            if (found) {
                while (from > 0 && values.get(from - 1).compareTo(lower) == 0) from--;
                while (to + 1 < values.size() && values.get(to + 1).compareTo(upper) == 0) to++;
                PerformanceTracker.displayOperationTime(timeStart, operation);
                matches = new ArrayList<>(values.subList(from, to + 1));
                System.out.println("Межі вибірки знайдено методом Collections.binarySearch()");
                return saveSelection(matches.toArray(MonthDay[]::new), "list", true, month);
            }
        }

        matches = new ArrayList<>(values.size());
        long timeStart = System.nanoTime();
        for (MonthDay value : values) {
            if (value.getMonthValue() == month) matches.add(value);
        }
        PerformanceTracker.displayOperationTime(timeStart, operation);
        System.out.println("Переглянуто елементів: " + values.size());
        return saveSelection(matches.toArray(MonthDay[]::new), "list", sorted, month);
    }

    private String selectionOperation(String structure, boolean sorted, int month) {
        String phase = sorted ? "після сортування" : "до сортування";
        return "вибірка даних: " + structure + ", " + phase + ", умова: дати місяця " + month;
    }

    private int saveSelection(MonthDay[] matches, String structure, boolean sorted, int month) {
        String phase = sorted ? "after" : "before";
        String filename = BasicDataOperations.SELECTION_FILE_PREFIX + "." + structure + "." + phase + ".data";
        DataFileHandler.writeArrayToFile(matches, filename);
        String location = structure.equals("array") ? "У масиві" : "У List";
        System.out.println(location + " знайдено " + matches.length
                + " входжень (повтори враховано). Умова: дати місяця " + month + ".");
        return matches.length;
    }
    // END CONDITION
}
