package com.hotel.avoris.exception;

public class NoSuchSearchException extends RuntimeException {

    public NoSuchSearchException() {
        super();
    }

    public NoSuchSearchException(String message) {
        super(message);
    }

    public NoSuchSearchException(String message, Throwable cause) {
        super(message, cause);
    }

    public NoSuchSearchException(Throwable cause) {
        super(cause);
    }

    protected NoSuchSearchException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
