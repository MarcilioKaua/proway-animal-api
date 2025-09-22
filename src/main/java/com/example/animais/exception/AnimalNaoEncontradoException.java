package com.example.animais.exception;

public class AnimalNaoEncontradoException extends RuntimeException{

    public AnimalNaoEncontradoException(String message) {
        super(message);
    }
}
