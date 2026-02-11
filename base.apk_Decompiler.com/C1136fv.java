package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.fv  reason: case insensitive filesystem */
public final class C1136fv extends Mu {

    /* renamed from: t  reason: collision with root package name */
    public final transient Object[] f14216t;

    /* renamed from: u  reason: collision with root package name */
    public final transient int f14217u;

    /* renamed from: v  reason: collision with root package name */
    public final transient int f14218v;

    public C1136fv(Object[] objArr, int i6, int i7) {
        this.f14216t = objArr;
        this.f14217u = i6;
        this.f14218v = i7;
    }

    public final Object get(int i6) {
        I7.i(i6, this.f14218v);
        Object obj = this.f14216t[i6 + i6 + this.f14217u];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final boolean j() {
        return true;
    }

    public final int size() {
        return this.f14218v;
    }
}
