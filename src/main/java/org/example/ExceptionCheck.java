package org.example;

class DocumentParseException extends Exception {
    private final ErrorType errorType;

    public DocumentParseException(String message, ErrorType errorType) {
        super(message);
        this.errorType = errorType;
    }

    public enum ErrorType {
        FILE_NOT_FOUND,
        UNSUPPORTED_VALUE_TYPE,
        MISSING_FIELD
    }
}


