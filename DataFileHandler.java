import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.MonthDay;
import java.util.ArrayList;
import java.util.List;
// import java.time.format.DateTimeFormatter;

/**
 * Клас DataFileHandler управляє роботою з файлами даних MonthDay.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів MonthDay з файлу.
     * 
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів MonthDay.
     */
    public static MonthDay[] loadArrayFromFile(String filePath) {
        List<MonthDay> values = new ArrayList<>();

        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = fileReader.readLine()) != null) {
                // Видаляємо можливі невидимі символи та BOM
                currentLine = currentLine.trim().replaceAll("^\\uFEFF", "");
                if (!currentLine.isEmpty()) {
                    MonthDay parsedDateTime = MonthDay.parse(currentLine);
                    values.add(parsedDateTime);
                }
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        }

        return values.toArray(MonthDay[]::new);
    }

    /**
     * Зберігає масив об'єктів MonthDay у файл.
     * 
     * @param dateTimeArray Масив об'єктів MonthDay.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(MonthDay[] dateTimeArray, String filePath) {
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath))) {
            for (MonthDay dateTimeElement : dateTimeArray) {
                fileWriter.write(dateTimeElement.toString());
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
