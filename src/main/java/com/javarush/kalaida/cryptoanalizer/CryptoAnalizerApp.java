package com.javarush.kalaida.cryptoanalizer;

import com.javarush.kalaida.cryptoanalizer.core.Alphabet;
import com.javarush.kalaida.cryptoanalizer.core.Buffer;
import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;

import java.util.Arrays;
import java.util.Scanner;

public class CryptoAnalizerApp {



    private final Scanner scanner;
    private final Buffer buffer;

    public CryptoAnalizerApp () {
        this.scanner = new Scanner(System.in);
        this.buffer = new Buffer();
    }

    public static void main(String[] args) {
        CryptoAnalizerApp cryptoAnalizerApp = new CryptoAnalizerApp();
        cryptoAnalizerApp.run();

    }


    public void run() {
        printWelcomeMessage();
        boolean isWork = true;
        while (isWork) {
            showMainMenu();
            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    processEncodeFile();
                    break;
                case "2":
                    processDecodeFile();
                    break;
                case "3":
                    showAlphabetInfo();
                    break;
                case "0":
                    System.out.println("\nДо свидания!");
                    isWork = false;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void printWelcomeMessage () {
            System.out.println("Шифр Цезаря v.1.0");
            System.out.println("Приложение для кодирования и декодирования текста");
            System.out.println("=".repeat(50));
    }

    private void showMainMenu() {
        System.out.println("ГЛАВНОЕ МЕНЮ: ");
        System.out.println("1. Закодировать файл (текст -> Шифр Цезаря)");
        System.out.println("2. Декодировать файл (Шифр цезаря -> текст)");
        System.out.println("3. Справка по алфавиту");
        System.out.println("0. Выход");
        System.out.print("Выберите действие. Введите нужную цифру: ");
    }

    private void processEncodeFile() {
        System.out.println("Кодирование файла:");
        String inputFile = getInputFilePath();
        String outputFile = getOutputFilePath();
        int key = getKey();
        try {
            buffer.bufferEncodeTextToFile(inputFile, outputFile, key);

            displaySuccessResult(inputFile, outputFile);
        }
        catch (CryptoAnalizerException e) {
            displayError(e.getMessage());
        }
    }

    private void processDecodeFile() {
        System.out.println("Расшифровка файла:");
        String inputFile = getInputFilePath();
        String outputFile = getOutputFilePath();
        int key = getKey();
        try {
            buffer.bufferDecodeTextToFile(inputFile, outputFile, key);
            displaySuccessResult(inputFile, outputFile);
        } catch (CryptoAnalizerException e){
            displayError(e.getMessage());
        }
    }

    private String getInputFilePath() {
        System.out.print("Введите путь к исходному файлу и его имя: ");
        return scanner.nextLine().trim();
    }

    private String getOutputFilePath() {
        System.out.print("Введите путь для результата и имя файла в который запишем результат: ");
        return scanner.nextLine().trim();
    }

    private int getKey(){
        System.out.println("Введите КЛЮЧ для шифрования/дешифрования: ");
        return scanner.nextInt();
    }

    private void displaySuccessResult( String inputFile, String outputFile) {
        System.out.println("\n Текст успешно обработан!");
        System.out.println("Исходный файл: " + inputFile);
        System.out.println("Результат: " + outputFile);
    }

    private void displayError (String message) {
        System.out.println("\n Ошибка: " + message + "\n");
    }

    private void showAlphabetInfo() {
        System.out.println("\n АЛФАВИТ (доступные буквы и символы для шифрования дешифрования)");
        System.out.println("────────────────");
        System.out.println(Arrays.toString(Alphabet.ALPHABET));
    }

}
