# Індивідуальне завдання з Java

Дослідження продуктивності обробки великих наборів даних. Варіант 16.

- Тип: MonthDay. Файл: list/MonthDay.data, 100 000 значень.
- List: Vector. Set: LinkedHashSet. Queue: ConcurrentLinkedQueue (FIFO).
- Точний пошук: --06-01. Вибірка: усі дати травня (--05-01…--05-31 включно).

Читач файлу збільшує буфер за потреби. Для невідсортованих даних програма
перевіряє всі дати. Після сортування межі травня шукаються бінарним пошуком.
Усі входження дат на межах враховуються. Якщо хоча б одна межа відсутня,
програма використовує повний обхід.

Час вимірюється через System.nanoTime(). Підготовка структур, запис у файли,
друк у консоль та копіювання готової вибірки виконуються поза заміром.
Для відсортованої вибірки замір показує час пошуку меж. Для невідсортованої
вибірки замір охоплює обхід і збирання знайдених значень.

## Запуск у PowerShell

Потрібен JDK 21 або новіший. Команди виконуються в корені проєкту.

Файл уже є в гілці. За потреби його можна завантажити повторно:

    Invoke-WebRequest "https://raw.githubusercontent.com/chdbc-samples/training-data-26/individual_example/list/MonthDay.data" -OutFile "list/MonthDay.data"

Компіляція, запуск і збереження логу:

    chcp 65001
    [Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
    javac -encoding UTF-8 --release 21 *.java
    java "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" BasicDataOperations "--06-01" "5" | Tee-Object -FilePath log.txt

У консолі та log.txt будуть кількості, результати операцій і тривалість у
наносекундах. Повні вибірки записуються у чотири файли
list/MonthDay.selection.{list,array}.{before,after}.data. Файли
list/MonthDay.sorted.{list,set,queue}.data містять відсортовані значення.
Вибірки, відсортовані файли й лог створюються локально під час запуску.
