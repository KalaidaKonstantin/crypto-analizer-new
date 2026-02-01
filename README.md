# Шифр Цезаря

//Use case 1: Шифрование текста

//Use case 2: Дешифрование текста


## Возможности проекта

- шифрование текста с помощью специального ключа;
- Дешифрование текста с помощью специального ключа;
- возможность работы с большими файлами;
- консольное меню.


## Содержимое проекта

#### 1. Core - константы, основная логика шифрования, буферизация операций ввода/вывода
   
[Alphabet.java](src/main/java/com/javarush/kalaida/cryptoanalizer/core/Alphabet.java)

[Buffer.java](src/main/java/com/javarush/kalaida/cryptoanalizer/core/Buffer.java)

[CaesarCipher.java](src/main/java/com/javarush/kalaida/cryptoanalizer/core/CaesarCipher.java)

#### 2. Exception - кастомное исключение для логики проекта

[CryptoAnalizerException.java](src/main/java/com/javarush/kalaida/cryptoanalizer/exception/CryptoAnalizerException.java)

#### 3. Model - модель данных

[ProcessingResult.java](src/main/java/com/javarush/kalaida/cryptoanalizer/model/ProcessingResult.java)

#### 4. Service - работа с файлами, валидация

[FileService.java](src/main/java/com/javarush/kalaida/cryptoanalizer/service/FileService.java)

[ValidatonService.java](src/main/java/com/javarush/kalaida/cryptoanalizer/service/ValidatonService.java)

#### 5. CryptoAnalizerApp - главный класс (точка входа)

[CryptoAnalizerApp.java](src/main/java/com/javarush/kalaida/cryptoanalizer/CryptoAnalizerApp.java)