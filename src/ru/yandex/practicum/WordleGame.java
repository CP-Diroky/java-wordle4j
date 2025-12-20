package ru.yandex.practicum;

import ru.yandex.practicum.Exceptions.NoAnswersException;
import ru.yandex.practicum.Exceptions.NoHintException;
import ru.yandex.practicum.Exceptions.OutOfStepsException;
import ru.yandex.practicum.Exceptions.WordNotFoundInDictionary;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    private LinkedHashMap<String, String> answers;

    private int steps;

    private WordleDictionary dictionary;

    private String secretWord;

    private WordleDictionaryLoader loader;

    private PrintWriter log = Wordle.getLog();

    private String hint;

    public WordleGame(String fileName, int steps) throws IOException {
        loader = new WordleDictionaryLoader(fileName);
        this.steps = steps;
        answers = new LinkedHashMap<>();
        createSecretWord();
    }

    public void createSecretWord() {
        dictionary = loader.getDictionary();
        Random random = new Random();
        int number = random.nextInt(dictionary.getWords().size());
        secretWord = dictionary.getWords().get(number);
        log.write("Загаданное слово:" + secretWord);
        log.write("\n");
        log.flush();
    }

    /* Метод для проверки совпадения введенного слова с загаданным:
    Приводим слово к нижнему регистру
    Проверяем, что слово присутствует в словаре
    Посимвольно сравниваем введённое слово с загаданным и через StringBuilder добавляем символы:
     '+' — буква совпадает и по значению, и по позиции
     '^' — буква присутствует в загаданном слове, но в другом месте
     '-' — буквы нет в загаданном слове
    Сохраняем результат сравнения для дальнейшего анализа и подсказок через переменную answers
    Уменьшаем количество оставшихся попыток.
     */
    public boolean isGuessRight(String answer) throws OutOfStepsException, WordNotFoundInDictionary {
        boolean isGuessRight = false;
        answer = answer.toLowerCase();
        if (!dictionary.getWords().contains(answer.toLowerCase())) {
            throw new WordNotFoundInDictionary("Такого слова нет в словаре!");
        }

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < answer.length(); i++) {
            if (answer.charAt(i) == secretWord.charAt(i)) {
                builder.append('+');
            } else if (answer.charAt(i) != secretWord.charAt(i) &&
                    secretWord.contains(String.valueOf(answer.charAt(i)))) {
                builder.append('^');
            } else {
                builder.append('-');
            }
        }
        answers.put(answer, builder.toString());

        if (!builder.toString().contains("^") && !builder.toString().contains("-")) {
            isGuessRight = true;
            return isGuessRight;
        }
        steps--;
        if (steps == 0) {
            throw new OutOfStepsException("Вы проиграли!!!!!!");
        }
        return isGuessRight;
    }

    /* Метод по получению подсказки
        Сохраняем список слов из словаря в переменную list
        Сохраняем символы для предыдущих ответов в переменную symbolsForEachAnswer
        Слово-подсказка должно давать те же символы для предыдущих ответов, что и загаданное слово
        Проходимся по списку слов и сравниваем слово из словаря с предыдущими ответами, символы сохраняем в переменную
        listOfSymbols, далее сравниваем содержимое listOfSymbols с symbolsForEachAnswer. Если символы совпадают, то
        возвращаем слово-подсказку, если нет, переходим к следующему слову из словаря
     */

    public void setHint() throws NoAnswersException, NoHintException {
        if (answers.isEmpty()) {
            throw new NoAnswersException("Вы не добавили ни одного ответа!");
        }
        List<String> list = loader.getDictionary().getWords(); // список слов из словаря
        StringBuilder builder = new StringBuilder();
        ArrayList<String> symbolsForEachAnswer = new ArrayList<>(); //получаем символы из предыдущих ответов
        ArrayList<String> listOfSymbols = new ArrayList<>(); // символы для текущего слова из списка
        for (String symbols : answers.values()) { // заполняем лист для символов предыдущих ответов
            symbolsForEachAnswer.add(symbols);
        }
        int i = 0;
        while (i < list.size()) {
            listOfSymbols.removeAll(listOfSymbols);
            for (String answer : answers.keySet()) {
                builder.delete(0, answer.length());
                for (int j = 0; j < answer.length(); j++) {
                    if (answer.charAt(j) == list.get(i).charAt(j)) {
                        builder.append('+');
                    } else if (answer.charAt(j) != list.get(i).charAt(j) &&
                            list.get(i).contains(String.valueOf(answer.charAt(j)))) {
                        builder.append('^');
                    } else {
                        builder.append('-');
                    }
                }
                listOfSymbols.add(builder.toString());
            }
            int countOfEquals = 0;
            for (int k = 0; k < listOfSymbols.size(); k++) {
                if (!listOfSymbols.get(k).equals(symbolsForEachAnswer.get(k))) {
                    break;
                } else {
                    countOfEquals++;
                }
            }
            if (countOfEquals == symbolsForEachAnswer.size() && !list.get(i).equals(secretWord)) {
                hint = list.get(i);
                return;
            }
            i++;
        }
        if (hint == null) {
            throw new NoHintException("Нет подсказки!");
        }
    }

    public String getHint() {
        return hint;
    }

    public String getSymbolsForAnswer(String answer) {
        return answers.get(answer.toLowerCase());
    }

    public int getSteps() {
        return steps;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public void setSecretWord(String secretWord) {
        this.secretWord = secretWord;
    }
}
