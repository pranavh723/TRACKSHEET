package O4;

import M4.k0;
import M4.m0;
import java.lang.Thread;

/* renamed from: O4.y1  reason: case insensitive filesystem */
public final class C0326y1 implements Thread.UncaughtExceptionHandler {
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new m0(k0.d(th).g("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}
