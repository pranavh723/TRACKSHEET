package com.google.android.gms.internal.ads;

import java.lang.Thread;

/* renamed from: com.google.android.gms.internal.ads.Xb  reason: case insensitive filesystem */
public final class C0855Xb implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12713a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f12714b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f12715c;

    public /* synthetic */ C0855Xb(C0862Yb yb, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i6) {
        this.f12713a = i6;
        this.f12714b = uncaughtExceptionHandler;
        this.f12715c = yb;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.f12713a) {
            case 0:
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f12714b;
                try {
                    this.f12715c.g(th);
                } catch (Throwable th2) {
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                    throw th2;
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
            default:
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f12714b;
                try {
                    this.f12715c.g(th);
                } catch (Throwable th3) {
                    if (uncaughtExceptionHandler2 != null) {
                        uncaughtExceptionHandler2.uncaughtException(thread, th);
                    }
                    throw th3;
                }
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                    return;
                }
                return;
        }
    }
}
