package ru.yandex.practicum;

import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {
    private WordleDictionary dictionary = new WordleDictionary();
    private PrintWriter log = Wordle.getLog();

    public WordleDictionaryLoader(String fileName) throws IOException {
        try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
            dictionary.fillDictionary(reader);
        }
    }

    public WordleDictionary getDictionary() {
        return dictionary;
    }
}
