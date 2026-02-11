package com.google.android.gms.internal.ads;

import M1.r;
import P1.F;
import P1.H;

/* renamed from: com.google.android.gms.internal.ads.Zc  reason: case insensitive filesystem */
public final class C0870Zc {

    /* renamed from: a  reason: collision with root package name */
    public final H f13070a;

    public C0870Zc(H h6) {
        this.f13070a = h6;
    }

    public final void a(long j, int i6) {
        long j5;
        D7 d7 = H7.f10141x0;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            H h6 = this.f13070a;
            h6.l();
            synchronized (h6.f4491a) {
                j5 = h6.f4490D;
            }
            if (j - j5 < 0) {
                F.m("Receiving npa decision in the past, ignoring.");
                return;
            }
            if (!((Boolean) rVar.f3038c.a(H7.f10148y0)).booleanValue()) {
                this.f13070a.f(-1);
                this.f13070a.g(j);
                return;
            }
            this.f13070a.f(i6);
            this.f13070a.g(j);
        }
    }
}
