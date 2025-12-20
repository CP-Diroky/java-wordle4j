package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.Exceptions.NoAnswersException;
import ru.yandex.practicum.Exceptions.NoHintException;
import ru.yandex.practicum.Exceptions.OutOfStepsException;
import ru.yandex.practicum.Exceptions.WordNotFoundInDictionary;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class WordleTest {


    // проверяем возвращается ли true если передать верный ответ
    @Test
    void ShouldBeTrueWhenGuessIsRight() throws IOException, WordNotFoundInDictionary, OutOfStepsException {
        WordleGame game = new WordleGame("words_ru.txt",5);
        Assertions.assertTrue(game.isGuessRight(game.getSecretWord()));
    }

    // проверяем правильно ли генерируются символы для ответов
    @Test
    void AreSymbolsCorrect() throws IOException, WordNotFoundInDictionary, OutOfStepsException {
        WordleGame game = new WordleGame("words_ru.txt",5);
        game.setSecretWord("герой");
        game.isGuessRight("гонец");
        Assertions.assertEquals("+^-^-", game.getSymbolsForAnswer("гонец"));
    }

    // проверяем не противоречит ли подсказка предыдущим ответом
    @Test
    void hintDoesNotContradictPreviousAnswers() throws IOException, WordNotFoundInDictionary, OutOfStepsException,
            NoAnswersException, NoHintException {
        WordleGame game = new WordleGame("words_ru.txt", 5);
        game.setSecretWord("герой");
        game.isGuessRight("гонец");
        String symbolsForFirstSecret = game.getSymbolsForAnswer("гонец");
        game.setHint();
        String hint = game.getHint();
        game.setSecretWord(hint);
        String symbolsForSecondSecret = game.getSymbolsForAnswer("гонец");
        Assertions.assertEquals(symbolsForFirstSecret, symbolsForSecondSecret);
    }


    // проверка изменения количества доступных шагов, при вызове метода один раз количество шагов должно быть равно 4
    @Test
    void StepShouldBeFourAfterOneGuess() throws IOException, WordNotFoundInDictionary, OutOfStepsException {
        WordleGame game = new WordleGame("words_ru.txt",5);
        game.isGuessRight("герой");
        Assertions.assertEquals(4,game.getSteps());
    }

    // проверка изменения количества доступных шагов, при вызове метода один раз количество шагов должно быть равно 3
    @Test
    void StepShouldBeThreeAfterTwoGuesses() throws IOException, WordNotFoundInDictionary, OutOfStepsException {
        WordleGame game = new WordleGame("words_ru.txt",5);
        game.isGuessRight("герой");
        game.isGuessRight("гонец");
        Assertions.assertEquals(3,game.getSteps());
    }

    // проверяем выбрасывается ли исключение OutOfStepsException когда шаги заканчиваются
    @Test
    void ShouldThrowExceptionWhenOutOfSteps() throws IOException, WordNotFoundInDictionary {
        try {
            WordleGame game = new WordleGame("words_ru.txt", 2);
            game.isGuessRight("герой");
            game.isGuessRight("герой");
        } catch (OutOfStepsException exception) {
            Assertions.assertNotNull(exception);
        }
    }

    // проверяем выбрасывается ли исключение WordNotFoundInDictionary когда слово не найдено в словаре
    @Test
    void ShouldThrowExceptionWhenWordNotInDictionary() throws IOException, OutOfStepsException {
        try {
            WordleGame game = new WordleGame("words_ru.txt", 5);
            game.isGuessRight("fgasc");
        } catch (WordNotFoundInDictionary exception) {
            Assertions.assertNotNull(exception);
        }
    }


    // проверяем создается ли словарь
    @Test
    void DictionaryIsNotEmpty() throws IOException, OutOfStepsException {
       WordleDictionaryLoader loader = new WordleDictionaryLoader("words_ru.txt");
       Assertions.assertFalse(loader.getDictionary().getWords().isEmpty());
    }







}
