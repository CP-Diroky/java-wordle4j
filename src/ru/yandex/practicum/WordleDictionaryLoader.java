package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {
    private WordleDictionary dictionary = new WordleDictionary();
    private PrintWriter log = Wordle.getLog();
    private ArrayList<String> unsortedDictionary = new ArrayList<>();

    public WordleDictionaryLoader(String fileName) throws IOException {
        try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (bufferedReader.ready()) {
                unsortedDictionary.add(bufferedReader.readLine());
            }
            dictionary.sortDictionary(unsortedDictionary);
        }
    }

    public WordleDictionary getDictionary() {
        return dictionary;
    }
}
