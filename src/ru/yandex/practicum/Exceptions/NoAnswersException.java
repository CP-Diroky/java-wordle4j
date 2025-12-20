package ru.yandex.practicum.Exceptions;

public class NoAnswersException extends RuntimeException {
    public NoAnswersException(String message) {
        super(message);
    }
}
