package xyz.sadiulhakim.exception;

import java.io.Serial;

public class DuplicateEntityException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1;

    public DuplicateEntityException(String message) {
        super(message);
    }
}
