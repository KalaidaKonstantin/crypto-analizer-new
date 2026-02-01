package com.javarush.kalaida.cryptoanalizer.core;

import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;
import com.javarush.kalaida.cryptoanalizer.model.ProcessingResult;
import com.javarush.kalaida.cryptoanalizer.service.FileService;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Buffer {

    private final FileService fileService;
    private final CaesarCipher caesarCiper;

    public Buffer () {
        this.fileService = new FileService();
        this.caesarCiper = new CaesarCipher();
    }

    public void bufferEncodeTextToFile (String input, String output, int key) throws CryptoAnalizerException {

        Path inputPath = fileService.pathToReadFile(input);
        Path outputPath = fileService.pathToWriteFile(output);
        try (BufferedReader reader = Files.newBufferedReader(inputPath);
             BufferedWriter writer = Files.newBufferedWriter(outputPath)){

            String line;

            while ((line = reader.readLine())!=null) {

                ProcessingResult result = caesarCiper.encodeText(key, line);

                writer.write(result.getOutputPreview(), 0, line.length());
                writer.flush();
            }

        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        catch (CryptoAnalizerException exc) {
            exc.getMessage();
        }
    }

    public void   bufferDecodeTextToFile (String input, String output, int key) throws CryptoAnalizerException {

        Path inputPath = fileService.pathToReadFile(input);
        Path outputPath = fileService.pathToWriteFile(output);
        try (BufferedReader reader = Files.newBufferedReader(inputPath);
             BufferedWriter writer = Files.newBufferedWriter(outputPath)){

            String line;

            while ((line = reader.readLine())!=null) {

                ProcessingResult result = caesarCiper.decodeText(key, line);

                writer.write(result.getOutputPreview(), 0, line.length());
                writer.flush();
            }

        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        catch (CryptoAnalizerException exc) {
            exc.getMessage();
        }
    }

}
