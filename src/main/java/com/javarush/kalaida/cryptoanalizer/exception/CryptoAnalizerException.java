package com.javarush.kalaida.cryptoanalizer.exception;

public class CryptoAnalizerException extends Exception {

    public CryptoAnalizerException (String message) {

        super(message);
    }

    public CryptoAnalizerException (String messege, Throwable th) {

        super (messege, th);
    }
}
