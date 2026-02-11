package com.google.android.gms.internal.ads;

import N2.c;
import android.os.SystemClock;
import m2.C2399a;

public final class Qo {

    /* renamed from: a  reason: collision with root package name */
    public final c f11539a;

    /* renamed from: b  reason: collision with root package name */
    public final long f11540b;

    /* renamed from: c  reason: collision with root package name */
    public final C2399a f11541c;

    public Qo(c cVar, long j, C2399a aVar) {
        this.f11539a = cVar;
        this.f11541c = aVar;
        aVar.getClass();
        this.f11540b = SystemClock.elapsedRealtime() + j;
    }
}
