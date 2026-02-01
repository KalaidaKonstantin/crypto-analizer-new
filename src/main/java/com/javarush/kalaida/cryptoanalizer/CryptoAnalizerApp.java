package com.javarush.kalaida.cryptoanalizer;

import com.javarush.kalaida.cryptoanalizer.core.Buffer;
import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;

import java.util.Scanner;

public class CryptoAnalizerApp {


    //private final FileService fileService;
    //private final CaesarCipher caesarCiper;
    private final Scanner scanner;
    private final Buffer buffer;

    public CryptoAnalizerApp () {
       // this.fileService = new FileService();
       // this.caesarCiper = new CaesarCipher();
        this.scanner = new Scanner(System.in);
        this.buffer = new Buffer();
    }
    //todo: Конструктор - Инициализация зависимостей

    static void main() {
        CryptoAnalizerApp cryptoAnalizerApp = new CryptoAnalizerApp();
        cryptoAnalizerApp.run();

        //todo: Создать экземпляр приложения и запустить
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
                /*case "3":
                    showAlphabetInfo();
                    break;*/
                case "0":
                    System.out.println("\nДо свидания!");
                    isWork = false;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void printWelcomeMessage () {
        //todo: Красивое приветствие с названием приложения
            System.out.println("Шифр Цезаря v.1.0");
            System.out.println("Приложение для кодирования и декодирования текста");
            System.out.println("=".repeat(50));
    }

    private void showMainMenu() {
        //todo: отобразить меню с вариантами действий
        System.out.println("ГЛАВНОЕ МЕНЮ: ");
        System.out.println("1. Закодировать файл (текст -> Шифр Цезаря)");
        System.out.println("2. Декодировать файл (Шифр цезаря -> текст)");
        //System.out.println("3. Справка по алфавиту Морзе");
        System.out.println("0. Выход");
        System.out.print("Выберите действие. Введите нужную цифру: ");
    }

    private void processEncodeFile() {
        //todo: обработка кодирования файла
        //1) получить пути файлов
        //2) прочитать исходный файл
        //3) закодировать текст
        //4) записать результат
        //5) показать успешный результат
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

       /* try  {
            //String context = fileService.readFile(inputFile);

            //ProcessingResult result = caesarCiper.encodeText(key, context);

            //fileService.writeFile(result.getOutputPreview(), outputFile);


            displaySuccessResult( inputFile, outputFile);
        } catch (CryptoAnalizerException e){
            displayError(e.getMessage());
        }*/

    }

    private void processDecodeFile() {
        //todo обработка декодирования файла
        //1) Получить пути файлов
        //2) прочитать файл
        //3) декодировать код Цезаря
        //4) записать результат
        //5) показать результат пользователю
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

        /*try {

        } catch (CryptoAnalizerException e){
            displayError(e.getMessage());
        }*/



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

        //todo: красивый вывод результата
        System.out.println("\n Текст успешно обработан!");
        System.out.println("Исходный файл: " + inputFile);
        System.out.println("Результат: " + outputFile);

        /*System.out.println("\nПревью:");
        System.out.println("Вход: " + result.getInputPreview());
        System.out.println("Выход: " + result.getOutputPreview());*/
    }

    private void displayError (String message) {
        System.out.println("\n Ошибка: " + message + "\n");
    }

}
