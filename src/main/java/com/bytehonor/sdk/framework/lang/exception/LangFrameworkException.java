package com.bytehonor.sdk.framework.lang.exception;

/**
 * SDK 内使用的通用非受检异常（运行时异常）。
 *
 * @author lijianqiang
 *
 */
public class LangFrameworkException extends RuntimeException {

    private static final long serialVersionUID = 7031815564816223750L;

    public LangFrameworkException() {
        super();
    }

    public LangFrameworkException(String message) {
        super(message);
    }

    public LangFrameworkException(String message, Throwable cause) {
        super(message, cause);
    }
}
