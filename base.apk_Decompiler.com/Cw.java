package com.google.android.gms.internal.ads;

import java.util.concurrent.TimeoutException;

public final class Cw extends TimeoutException {
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
