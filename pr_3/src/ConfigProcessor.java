import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Клас для обробки декількох наборів вхідних даних із файлу конфігурації (Частина 2).
 */
public class ConfigProcessor {

    /**
     * Зчитує набори даних із файлу config.txt та обробляє кожен із них.
     *
     * @param configFileName шлях до файлу конфігурації
     * @param writer         потік для запису результатів у файл output.txt
     */
    public void processConfig(String configFileName, PrintWriter writer) {
        Main.writeOutput("\n=== Part 2 (config.txt) ===", writer);
        File file = new File(configFileName);

        try (Scanner fileScanner = new Scanner(file)) {
            if (!fileScanner.hasNextLine()) {
                Main.writeOutput("Error: config.txt is empty.", writer);
                return;
            }

            String firstLine = fileScanner.nextLine().trim();
            int count = parseCount(firstLine);

            if (count <= 0) {
                Main.writeOutput("Error: invalid number of datasets in the first line.", writer);
                return;
            }

            for (int setNumber = 1; setNumber <= count; setNumber++) {
                if (!fileScanner.hasNextLine()) {
                    Main.writeOutput("Set #" + setNumber + ": Error - missing data line.", writer);
                    continue;
                }

                String dataLine = fileScanner.nextLine();
                processSingleSet(setNumber, dataLine, writer);
            }
        } catch (FileNotFoundException e) {
            Main.writeOutput("Error: file " + configFileName + " not found.", writer);
        }
    }

    /**
     * Перевіряє та перетворює перший рядок файлу на кількість наборів даних.
     *
     * @param line рядок із кількістю наборів
     * @return ціле число наборів або -1 у разі помилки
     */
    private int parseCount(String line) {
        try (Scanner lineScanner = new Scanner(line)) {
            if (lineScanner.hasNextInt()) {
                return lineScanner.nextInt();
            } else {
                return -1;
            }
        }
    }

    /**
     * Валідує та обчислює один набір вхідних даних (b та i).
     *
     * @param setNumber порядковий номер набору
     * @param dataLine  рядок із даними з файлу
     * @param writer    потік для запису у файл output.txt
     */
    private void processSingleSet(int setNumber, String dataLine, PrintWriter writer) {
        try (Scanner lineScanner = new Scanner(dataLine)) {
            if (!lineScanner.hasNextBoolean()) {
                Main.writeOutput("Set #" + setNumber + ": Error - invalid boolean value.", writer);
                return;
            }
            boolean b = lineScanner.nextBoolean();

            if (!lineScanner.hasNextInt()) {
                Main.writeOutput("Set #" + setNumber + ": Error - invalid integer value.", writer);
                return;
            }
            int i = lineScanner.nextInt();

            int result = Main.calculateResult(b, i);
            Main.writeOutput("Set #" + setNumber + " (b = " + b + ", i = " + i + "): Result = " + result, writer);
        }
    }
}