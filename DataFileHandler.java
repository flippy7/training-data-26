import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.MonthDay;
import java.util.Arrays;
import java.util.stream.Collectors;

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
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath))) {
            return fileReader.lines()
                    // Видаляємо пробіли на краях рядка та початковий BOM.
                    .map(line -> line.trim().replaceAll("^\\uFEFF", ""))
                    .filter(line -> !line.isEmpty())
                    .map(MonthDay::parse)
                    .toArray(MonthDay[]::new);
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        }
    }

    /**
     * Зберігає масив об'єктів MonthDay у файл.
     * 
     * @param dateTimeArray Масив об'єктів MonthDay.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(MonthDay[] dateTimeArray, String filePath) {
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath))) {
            String content = Arrays.stream(dateTimeArray)
                    .map(MonthDay::toString)
                    .collect(Collectors.joining(System.lineSeparator()));
            fileWriter.write(content);
            if (dateTimeArray.length > 0) {
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
