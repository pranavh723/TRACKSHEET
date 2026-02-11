package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class Lv {

    /* renamed from: d  reason: collision with root package name */
    public static final Lv f10749d = new Lv();

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f10750a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f10751b;

    /* renamed from: c  reason: collision with root package name */
    public Lv f10752c;

    public Lv() {
        this.f10750a = null;
        this.f10751b = null;
    }

    public Lv(Runnable runnable, Executor executor) {
        this.f10750a = runnable;
        this.f10751b = executor;
    }
}
