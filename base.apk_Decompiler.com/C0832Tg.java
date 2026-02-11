package com.google.android.gms.internal.ads;

import O1.m;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.Tg  reason: case insensitive filesystem */
public final class C0832Tg implements m {

    /* renamed from: r  reason: collision with root package name */
    public final Hh f11981r;

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f11982s = new AtomicBoolean(false);

    /* renamed from: t  reason: collision with root package name */
    public final AtomicBoolean f11983t = new AtomicBoolean(false);

    public C0832Tg(Hh hh) {
        this.f11981r = hh;
    }

    public final void F3() {
    }

    public final void L1() {
    }

    public final void R(int i6) {
        this.f11982s.set(true);
        AtomicBoolean atomicBoolean = this.f11983t;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.f11981r.l1(new C1509oa(28));
        }
    }

    public final void j2() {
        AtomicBoolean atomicBoolean = this.f11983t;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            this.f11981r.l1(new C1509oa(28));
        }
    }

    public final void p3() {
        this.f11981r.l1(new Gh(0));
    }

    public final void q1() {
    }
}
