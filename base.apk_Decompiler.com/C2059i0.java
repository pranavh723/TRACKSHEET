package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.measurement.i0  reason: case insensitive filesystem */
public final class C2059i0 implements ThreadFactory {

    /* renamed from: r  reason: collision with root package name */
    public final ThreadFactory f18455r = Executors.defaultThreadFactory();

    public C2059i0(C2089o0 o0Var) {
        Objects.requireNonNull(o0Var);
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f18455r.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
