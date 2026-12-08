import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Головний клас практичної роботи №3 (Варіант 4).
 * Виконує читання даних із файлів, обчислення за алгоритмом та запис результатів.
 */
public class Main {

    /**
     * Точка входу в програму. Запускає Частину 1 та Частину 2.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        String inputFileName = "input.txt";
        String configFileName = "config.txt";
        String outputFileName = "output.txt";

        try (PrintWriter writer = new PrintWriter(outputFileName)) {
            processPart1(inputFileName, writer);

            ConfigProcessor processor = new ConfigProcessor();
            processor.processConfig(configFileName, writer);
        } catch (FileNotFoundException e) {
            System.out.println("Error: cannot create or write to " + outputFileName);
        }
    }

    /**
     * Виконує Частину 1: зчитує b та i з файлу input.txt, перевіряє їх та виводить результат.
     *
     * @param inputFileName шлях до вхідного файлу
     * @param writer        потік для запису у файл output.txt
     */
    public static void processPart1(String inputFileName, PrintWriter writer) {
        writeOutput("=== Part 1 (input.txt) ===", writer);
        File file = new File(inputFileName);

        try (Scanner scanner = new Scanner(file)) {
            if (!scanner.hasNextBoolean()) {
                writeOutput("Error: invalid or missing boolean value b in input.txt.", writer);
                return;
            }
            boolean b = scanner.nextBoolean();

            if (!scanner.hasNextInt()) {
                writeOutput("Error: invalid or missing integer value i in input.txt.", writer);
                return;
            }
            int i = scanner.nextInt();

            int result = calculateResult(b, i);
            writeOutput("Input: b = " + b + ", i = " + i, writer);
            writeOutput("Result = " + result, writer);
        } catch (FileNotFoundException e) {
            writeOutput("Error: file " + inputFileName + " not found.", writer);
        }
    }

    /**
     * Обчислює результат за блок-схемою 4-го варіанту.
     *
     * @param b логічне значення
     * @param i ціле число
     * @return обчислений результат
     */
    public static int calculateResult(boolean b, int i) {
        int result = 0;

        if (b) {
            if (i <= -6) {
                result = i - 10;
            } else {
                result = i + 1;
            }
        } else {
            if (i < 8) {
                result = i - 1;
            } else {
                result = i + 10;
            }
        }

        return result;
    }

    /**
     * Виводить рядок одночасно в консоль та у файл output.txt.
     *
     * @param text   текст для виведення
     * @param writer потік для запису у файл
     */
    public static void writeOutput(String text, PrintWriter writer) {
        System.out.println(text);
        writer.println(text);
    }
}