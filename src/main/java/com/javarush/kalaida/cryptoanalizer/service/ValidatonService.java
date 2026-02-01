package com.javarush.kalaida.cryptoanalizer.service;

import com.javarush.kalaida.cryptoanalizer.core.Alphabet;
import com.javarush.kalaida.cryptoanalizer.exception.CryptoAnalizerException;

import java.util.Arrays;

public class ValidatonService {
    public void validateTextForEncodingOrDecoding (String txt) throws CryptoAnalizerException {

        if (txt == null || txt.trim().isEmpty()) {
            throw new CryptoAnalizerException("Текст для шифрования/дешифрования не может быть пустым!");
        }
        String textToLowerCase = txt.toLowerCase();
        char [] symbols =textToLowerCase.trim().toCharArray();
        for (int i=0; i< symbols.length; i++) {
                if (Arrays.binarySearch(Alphabet.ALPHABET, symbols[i])==-1) {
                    throw new CryptoAnalizerException ("Данный символ " + symbols[i] + "отсутствует в алфавите!");
                }
            }
        }

    public boolean isValidKey (int key) throws CryptoAnalizerException {
        //todo валидация кода
        if (key == 0) {
            throw new CryptoAnalizerException("Ключ не может быть равен нулю!");
        }
        if (key < 0) {
            throw new CryptoAnalizerException("Ключ не может быть меньше нуля");
        }
        if (key > (Alphabet.ALPHABET.length-1)) {
            throw new CryptoAnalizerException ("Ключ слишком большой!");
        }
        return true;
    }
    }

