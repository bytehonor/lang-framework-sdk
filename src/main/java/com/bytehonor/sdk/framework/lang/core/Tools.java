package com.bytehonor.sdk.framework.lang.core;

public class Tools {

    public static void require(boolean expression, String message) {
        if (expression == false) {
            throw new IllegalArgumentException(message);
        }
    }
}
