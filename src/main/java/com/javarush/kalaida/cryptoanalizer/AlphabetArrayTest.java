package com.javarush.kalaida.cryptoanalizer;

import java.util.Arrays;

public class AlphabetArrayTest {
    static void main() {
         char [] alphabet = {'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л',
                'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я',
                '.', ',', '"', ':', ';', '!', '?', ' '} ;
        Arrays.sort(alphabet);
        System.out.println(Arrays.toString(alphabet));

    }
}
