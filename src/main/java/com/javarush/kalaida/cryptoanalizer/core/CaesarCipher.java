package com.javarush.kalaida.cryptoanalizer.core;

import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;
import com.javarush.kalaida.cryptoanalizer.model.ProcessingResult;
import com.javarush.kalaida.cryptoanalizer.service.ValidatonService;

import java.util.Arrays;

public class CaesarCipher {
    private final ValidatonService validatonService;

    public CaesarCipher (){
        this.validatonService = new ValidatonService();
    }

    public  ProcessingResult encodeText (int key, String text) throws CryptoAnalizerException {
        //todo кодирование текста в шифр цезаря
        //validatonService.validateTextForEncodingOrDecoding(text);
        validatonService.isValidKey (key);
        String textToLowerCase = text.toLowerCase();
        char [] symbols =textToLowerCase.trim().toCharArray();
        for (int i=0; i<symbols.length; i++){
            int searchSymbolInAlphabet = Arrays.binarySearch(Alphabet.ALPHABET, symbols[i]);
            symbols [i] = Alphabet.ALPHABET[(searchSymbolInAlphabet+key)%Alphabet.ALPHABET.length];
        }
        String encodedText = String.valueOf(symbols);

        return new ProcessingResult(true, "Текст успешно закодирован", getPreview(text),
                getPreview(encodedText));

        // 1) валидировать входной текст
        // 2) пройтись по всем символам
        // 3) найти ключ
        // 4) Собрать результат
        // 5) вернуть ProcessingResult
    }

    public ProcessingResult decodeText (int key, String caesarCipher) throws CryptoAnalizerException {
        //todo декодирование шифр цезаря в тукст
        // 1) валидировать шифр цезаря
        // 2) пройтись по всем символам
        // 3) Обработать текст с помощью ключа
        // 4) Собрать результат
        // 5) вернуть ProcessingResult

        //validatonService.validateTextForEncodingOrDecoding(caesarCipher);
        validatonService.isValidKey (key);
        String textToLowerCase = caesarCipher.toLowerCase();
        char [] symbols =textToLowerCase.trim().toCharArray();
        for (int i=0; i<symbols.length; i++){
            int searchSymbolInAlphabet = Arrays.binarySearch(Alphabet.ALPHABET, symbols[i]);
            symbols [i] = Alphabet.ALPHABET[(Math.abs((searchSymbolInAlphabet-key)%Alphabet.ALPHABET.length))];
        }
        String decodedText = String.valueOf(symbols);
        return new ProcessingResult(true, "Текст успешно расшифрован", getPreview(caesarCipher),
                getPreview(decodedText));
    }


    // Добавить еще Брут метод!!

    public String getPreview (String text) {
        // todo создать превью текста
        //1) если текст короткий вернуть как есть
        //2) если длинный обрезать и добавить ":"
        if (text.length() <= 100) {
            return text;
        }
        return text.substring(0, 99) + "...";
    }

}
