package com.javarush.kalaida.cryptoanalizer.core;

public class Alphabet {

    public static final char [] ALPHABET = {' ', '!', '"', ',', '.', ':', ';', '?', 'а', 'б', 'в', 'г', 'д',
            'е', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш',
            'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я', 'ё'} ;

    static {
        //todo инициализировать алфавит
        //1) заполнить алфавит
        //2) заполнить цифры
        //3) заполнить знаки пунктуации
    }

    private Alphabet(){

    }
    /*public static char [] getSotedArray () {
        // посмотреть нужно ли преобразовывать массив строк в чар если нужно изменить константу
        Arrays.sort(ALPHABET);
        return sortedAlphabet;*/
    }

