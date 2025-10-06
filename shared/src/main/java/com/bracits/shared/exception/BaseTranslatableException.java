package com.bracits.shared.exception;

import lombok.Getter;

@Getter
public class BaseTranslatableException extends RuntimeException {

    private final String errorCode;
    private final Object[] messageArgs;

    /**
     * Constructs a new BaseTranslatableException with the specified error code, message, and cause.
     *
     * @param errorCode the error code
     */
    public BaseTranslatableException(String errorCode) {
        super(errorCode, null);
        this.errorCode = errorCode;
        this.messageArgs = new Object[0];
    }

    /**
     * Constructs a new BaseTranslatableException with the specified error code, message, and cause.
     *
     * @param errorCode the error code
     * @param cause the cause of this exception
     */
    public BaseTranslatableException(String errorCode, Throwable cause) {
        super(errorCode, cause);
        this.errorCode = errorCode;
        this.messageArgs = new Object[0];
    }

    /**
     * Constructs a new BaseTranslatableException with the specified error code, message, and message arguments.
     * Message arguments can be used for parameterized messages in internationalization.
     *
     * @param errorCode the error code
     * @param message the detail message
     * @param messageArgs the message arguments for parameterized messages
     */
    public BaseTranslatableException(String errorCode, String message, Object... messageArgs) {
        super(message);
        this.errorCode = errorCode;
        this.messageArgs = messageArgs;
    }

    /**
     * Constructs a new BaseTranslatableException with the specified error code, message, cause, and message arguments.
     *
     * @param errorCode the error code
     * @param message the detail message
     * @param cause the cause of this exception
     * @param messageArgs the message arguments for parameterized messages
     */
    public BaseTranslatableException(String errorCode, String message, Throwable cause, Object... messageArgs) {
        super(message, cause);
        this.errorCode = errorCode;
        this.messageArgs = messageArgs;
    }
}
