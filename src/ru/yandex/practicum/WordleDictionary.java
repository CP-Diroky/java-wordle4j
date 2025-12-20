package ru.yandex.practicum;


import java.io.PrintWriter;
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


    public List<String> sortDictionary(List<String> unsortedDictionary) {
        words = new ArrayList<>();
        for (int i = 0; i < unsortedDictionary.size(); i++) {
            if (unsortedDictionary.get(i).length() != 5) {
                continue;
            }
            if (!words.contains(unsortedDictionary.get(i))) {
                StringBuilder builder = new StringBuilder(unsortedDictionary.get(i));
                for (int j = 0; j < builder.length(); j++) {
                    if (builder.charAt(j) == 'ё') {
                        builder.replace(j, j + 1, "e");
                    }
                }
                words.add(builder.toString());
            }
        }
        log.write("Словарь создан!");
        log.write("\n");
        log.flush();
        return words;
    }

    public List<String> getWords() {
        return words;
    }
}

