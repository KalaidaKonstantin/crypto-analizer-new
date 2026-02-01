package com.javarush.kalaida.cryptoanalizer.service;

import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileService {

    /*public String readFile (String filePath) throws CryptoAnalizerException {
        // todo чтение файла с валидацией
        // 1) преобразовать путь в  Path
        // 2) проверить существование файла
        // 3) проверить права на чтение
        // 4) проверить содержимое
        // 5) обработать IOException
       try {
           Path inputPath = Path.of(filePath);
           if (!Files.exists(inputPath)) {
               //System.out.println("файл существует");
               throw new CryptoAnalizerException("Файл несуществует. " + filePath + " Введите другой путь или ссылку на файл");
           }
           if (!Files.isReadable(inputPath)) {
               throw new CryptoAnalizerException("Нет прав на чтение файла" + filePath);
           }
           if (Files.size(inputPath) == 0) {
               throw new CryptoAnalizerException("Файл пуст" + filePath);
               //Files.lines(inputPath).toString();
           } else return Files.readString(inputPath);
       }*/


        public Path pathToReadFile (String filePath) throws CryptoAnalizerException {
            // todo чтение файла с валидацией
            // 1) преобразовать путь в  Path
            // 2) проверить существование файла
            // 3) проверить права на чтение
            // 4) проверить содержимое
            // 5) обработать IOException
            try {
                Path inputPath = Path.of(filePath);
                if (!Files.exists(inputPath)) {
                    //System.out.println("файл существует");
                    throw new CryptoAnalizerException("Файл несуществует. " + filePath + " Введите другой путь или ссылку на файл");
                }
                if (!Files.isReadable(inputPath)) {
                    throw new CryptoAnalizerException("Нет прав на чтение файла" + filePath);
                }
                if (Files.size(inputPath) == 0) {
                    throw new CryptoAnalizerException("Файл пуст" + filePath);
                    //Files.lines(inputPath).toString();
                } else return inputPath;
            }

       catch (IOException exc) {
            throw new CryptoAnalizerException("Ошибка чтения файла" + exc.getMessage(), exc);
       }
        }


    /*public void writeFile (String content, String filePath) throws CryptoAnalizerException {
        //todo запись файла с созданием директории

        try {
            Path outputPath = Path.of(filePath);
            Path parentDir = outputPath.getParent();
            if (parentDir != null && !Files.exists(parentDir)) {
                Files.createDirectory(parentDir);
            }
            Files.writeString(outputPath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exc) {
            throw new CryptoAnalizerException("Ошибка записи файла" + exc.getMessage(), exc);
        }

    }*/

    public Path pathToWriteFile ( String filePath) throws CryptoAnalizerException {
        //todo запись файла с созданием директории

        try {
            Path outputPath = Path.of(filePath);
            Path parentDir = outputPath.getParent();
            if (parentDir != null && !Files.exists(parentDir)) {
                Files.createDirectory(parentDir);
            }
          return outputPath;
        } catch (IOException exc) {
            throw new CryptoAnalizerException("Ошибка записи файла" + exc.getMessage(), exc);
        }

    }

    /*public boolean isFileFullReaded () {
        //todo проверка существования файла
        if (readFile()) {
            System.out.println("Файл существует");
            return true;
        } else return false;
    }*/
}
