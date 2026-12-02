package com.vijay.livestock.exception;

public class DuplicateTagException extends RuntimeException {
    public DuplicateTagException(String tagId) {
        super("An animal with tagId '" + tagId + "' already exists");
    }
}
