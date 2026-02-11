package com.google.android.gms.internal.ads;

import n.C2477s;

public final class QE extends Exception {

    /* renamed from: r  reason: collision with root package name */
    public final int f11492r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f11493s;

    /* renamed from: t  reason: collision with root package name */
    public final WG f11494t;

    public QE(int i6, WG wg, boolean z3) {
        super(C2477s.c(i6, "AudioTrack write failed: "));
        this.f11493s = z3;
        this.f11492r = i6;
        this.f11494t = wg;
    }
}
