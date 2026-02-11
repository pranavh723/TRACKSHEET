package com.google.android.gms.internal.ads;

public final class Iv {

    /* renamed from: c  reason: collision with root package name */
    public static final Iv f10372c;

    /* renamed from: d  reason: collision with root package name */
    public static final Iv f10373d;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10374a;

    /* renamed from: b  reason: collision with root package name */
    public final RuntimeException f10375b;

    static {
        if (Sv.f11911u) {
            f10373d = null;
            f10372c = null;
            return;
        }
        f10373d = new Iv(false, (RuntimeException) null);
        f10372c = new Iv(true, (RuntimeException) null);
    }

    public Iv(boolean z3, RuntimeException runtimeException) {
        this.f10374a = z3;
        this.f10375b = runtimeException;
    }
}
