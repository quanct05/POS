package com.pos.exception;

/**
 * Ngoại lệ runtime dùng chung trong ứng dụng.
 */
public class AppException extends RuntimeException {

    public AppException(String message) {
        super(message);
    }

    public AppException(String message, Throwable cause) {
        super(message, cause);
    }
}
