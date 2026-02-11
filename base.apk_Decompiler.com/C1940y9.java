package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.y9  reason: case insensitive filesystem */
public final class C1940y9 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f17711a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f17712b = false;

    /* renamed from: c  reason: collision with root package name */
    public float f17713c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f17714d = new AtomicBoolean(false);

    public final synchronized boolean a(boolean z3) {
        if (!this.f17714d.get()) {
            return z3;
        }
        return this.f17711a;
    }
}
