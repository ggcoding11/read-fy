package com.read_fy.api.exceptions;

public class UserAlreadyExists extends RuntimeException {
    public UserAlreadyExists() {
        super("Um usuário com esse email já existe no sistema!");
    }
}
