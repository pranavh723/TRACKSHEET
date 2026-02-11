package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.fB  reason: case insensitive filesystem */
public final class C1109fB extends C1618qv {

    /* renamed from: s  reason: collision with root package name */
    public int f14115s = 0;

    /* renamed from: t  reason: collision with root package name */
    public final int f14116t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C1283jB f14117u;

    public C1109fB(C1283jB jBVar) {
        super(1);
        this.f14117u = jBVar;
        this.f14116t = jBVar.h();
    }

    public final byte a() {
        int i6 = this.f14115s;
        if (i6 < this.f14116t) {
            this.f14115s = i6 + 1;
            return this.f14117u.f(i6);
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.f14115s < this.f14116t;
    }
}
