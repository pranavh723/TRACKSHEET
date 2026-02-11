package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.Ea  reason: case insensitive filesystem */
public final class C0721Ea implements C0959bu {

    /* renamed from: s  reason: collision with root package name */
    public static C0721Ea f9478s;

    /* renamed from: r  reason: collision with root package name */
    public final AtomicBoolean f9479r;

    public /* synthetic */ C0721Ea(AtomicBoolean atomicBoolean) {
        this.f9479r = atomicBoolean;
    }

    public Object a() {
        return Boolean.valueOf(this.f9479r.get());
    }

    public C0721Ea() {
        this.f9479r = new AtomicBoolean(false);
    }
}
