package ru.yandex.practicum;

import ru.yandex.practicum.Exceptions.NoAnswersException;
import ru.yandex.practicum.Exceptions.NoHintException;
import ru.yandex.practicum.Exceptions.OutOfStepsException;
import ru.yandex.practicum.Exceptions.WordNotFoundInDictionary;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {
    static PrintWriter log = createLog();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            WordleGame game = new WordleGame("words_ru.txt", 6);
            System.out.println("Загадано слово, количество букв в слове: 5. У вас есть " + game.getSteps() + " попыток");
            int command;
            String input;
            while (true) {
                System.out.println("Введите команду");
                System.out.println("1 - Ввести слово:");
                System.out.println("2 - Получить подсказку");
                System.out.println("3 - Завершить программу");
                input = scanner.next();
                try {
                    Integer.parseInt(input);
                } catch (NumberFormatException exception) {
                    System.out.println("Неверный ввод!");
                    log.write(exception.getMessage() + ": " + Arrays.toString(exception.getStackTrace()));
                    log.write("\n");
                    log.flush();
                    continue;
                }
                command = Integer.parseInt(input);
                    switch (command) {
                        case 1:
                            System.out.println("Введите слово:");
                            String answer = scanner.next();
                            try {
                                boolean isGuessRight = game.isGuessRight(answer);
                                if (isGuessRight) {
                                    System.out.println("Вы победили! Правильное слово: " + answer);
                                    return;
                                } else {
                                    System.out.println(game.getSymbolsForAnswer(answer));
                                }
                            } catch (WordNotFoundInDictionary exception) {
                                log.write(exception.getMessage() + ": " + Arrays.toString(exception.getStackTrace()));
                                log.write("\n");
                                log.flush();
                                System.out.println(exception.getMessage());
                            }
                            break;
                        case 2:
                            try {
                                game.setHint();
                                System.out.println(game.getHint());
                            } catch (NoHintException | NoAnswersException exception) {
                                log.write(exception.getMessage() + ": " + Arrays.toString(exception.getStackTrace()));
                                log.write("\n");
                                log.flush();
                                System.out.println(exception.getMessage());
                            }
                            break;
                        case 3:
                            System.out.println("Программа завершена!");
                            return;
                        default:
                            System.out.println("Неверный ввод!");
                    }
            }

        } catch (IOException exception) {
            log.write(exception.getMessage() + ": " + Arrays.toString(exception.getStackTrace()));
            log.write("\n");
            log.flush();
        } catch (OutOfStepsException exception) {
            log.write(exception.getMessage() + ": " + Arrays.toString(exception.getStackTrace()));
            log.write("\n");
            log.flush();
            System.out.println(exception.getMessage());
        } finally {
            log.flush();
            log.close();
        }

    }

    public static PrintWriter createLog() {
        try {
            FileWriter file = new FileWriter("log.txt", StandardCharsets.UTF_8);
            log = new PrintWriter(file);
            return log;
        } catch (IOException exception) {
            exception.printStackTrace();
            return null;
        }

    }

    public static PrintWriter getLog() {
        return log;
    }
}
