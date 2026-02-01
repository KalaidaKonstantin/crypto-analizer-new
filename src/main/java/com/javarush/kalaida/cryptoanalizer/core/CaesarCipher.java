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
    }

    public ProcessingResult decodeText (int key, String caesarCipher) throws CryptoAnalizerException {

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



    public String getPreview (String text) {

        if (text.length() <= 100) {
            return text;
        }
        return text.substring(0, 99) + "...";
    }

}
