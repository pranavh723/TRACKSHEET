package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.bv  reason: case insensitive filesystem */
public final class C0960bv extends Mu {

    /* renamed from: v  reason: collision with root package name */
    public static final C0960bv f13573v = new C0960bv(0, new Object[0]);

    /* renamed from: t  reason: collision with root package name */
    public final transient Object[] f13574t;

    /* renamed from: u  reason: collision with root package name */
    public final transient int f13575u;

    public C0960bv(int i6, Object[] objArr) {
        this.f13574t = objArr;
        this.f13575u = i6;
    }

    public final int b(int i6, Object[] objArr) {
        Object[] objArr2 = this.f13574t;
        int i7 = this.f13575u;
        System.arraycopy(objArr2, 0, objArr, i6, i7);
        return i6 + i7;
    }

    public final int c() {
        return this.f13575u;
    }

    public final int f() {
        return 0;
    }

    public final Object get(int i6) {
        I7.i(i6, this.f13575u);
        Object obj = this.f13574t[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final boolean j() {
        return false;
    }

    public final Object[] k() {
        return this.f13574t;
    }

    public final int size() {
        return this.f13575u;
    }
}
