package com.javarush.kalaida.cryptoanalizer.service;

import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileService {

        public Path pathToReadFile (String filePath) throws CryptoAnalizerException {

            try {
                Path inputPath = Path.of(filePath);
                if (!Files.exists(inputPath)) {
                    throw new CryptoAnalizerException("Файл несуществует. " + filePath + " Введите другой путь или ссылку на файл");
                }
                if (!Files.isReadable(inputPath)) {
                    throw new CryptoAnalizerException("Нет прав на чтение файла" + filePath);
                }
                if (Files.size(inputPath) == 0) {
                    throw new CryptoAnalizerException("Файл пуст" + filePath);
                } else return inputPath;
            }

       catch (IOException exc) {
            throw new CryptoAnalizerException("Ошибка чтения файла" + exc.getMessage(), exc);
       }
        }

    public Path pathToWriteFile ( String filePath) throws CryptoAnalizerException {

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
}
