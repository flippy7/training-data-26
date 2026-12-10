import java.time.MonthDay;
import java.time.format.DateTimeFormatter;

/** Координатор пошуку точного значення та значень у заданому інтервалі. */
public class BasicDataOperations {
    static final String PATH_TO_DATA_FILE = "list/MonthDay.data";
    static final String SORTED_FILE_PREFIX = "list/MonthDay.sorted";

    static final String SELECTION_FILE_PREFIX = "list/MonthDay.selection";

    public static void main(String[] args) {
        if (args.length != 2 && args.length != 3) { // дата для пошуку та номер місяця
            System.err.println("Використання: java BasicDataOperations <значення> <місяць> [файл-даних]");
            System.err.println("Приклад: java BasicDataOperations \"--06-01\" \"5\"");
            System.exit(1);
            return;
        }
        MonthDay searched;
        int month;
        try {
            searched = MonthDay.parse(args[0], DateTimeFormatter.ofPattern("'--'MM-dd"));
            month = Integer.parseInt(args[1]);
            if (month < 1 || month > 12) {
                throw new IllegalArgumentException("Некоректний номер місяця");
            }
        } catch (RuntimeException exception) {
            System.err.println("Некоректні аргументи: " + exception.getMessage());
            System.exit(1);
            return;
        }

        String file = args.length == 3 ? args[2] : PATH_TO_DATA_FILE;
        try {
            MonthDay[] values = DataFileHandler.loadArrayFromFile(file);
            System.out.println("Точне значення для пошуку: " + searched);
            System.out.println("Завантажено значень: " + values.length);
            System.out.println("LIST");
            new BasicDataOperationsUsingList(searched, values).executeDataOperations(month);
            System.out.println("SET");
            new BasicDataOperationsUsingSet(searched, values).executeDataAnalysis();
            System.out.println("QUEUE");
            new BasicDataOperationsUsingQueue(searched, values).runDataProcessing();
        } catch (Exception exception) {
            System.err.println("Помилка обробки даних: " + exception.getMessage());
            System.exit(1);
        }
    }
}
