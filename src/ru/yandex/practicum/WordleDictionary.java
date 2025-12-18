package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    private List<String> words;
    private PrintWriter log = Wordle.getLog();


    public List<String> fillDictionary(Reader file) throws IOException {
        words = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(file)) {
            while (reader.ready()) {
                StringBuilder word = new StringBuilder(reader.readLine().toLowerCase());
                if (word.length() != 5) {
                    continue;
                }
                if (!words.contains(word.toString())) {
                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == 'ё') {
                            word.replace(i, i + 1, "e");
                        }
                    }
                    words.add(word.toString());
                }
            }
            log.write("Словарь создан!");
            log.write("\n");
            log.flush();
        }
        return words;
    }

    public List<String> getWords() {
        return words;
    }
}
