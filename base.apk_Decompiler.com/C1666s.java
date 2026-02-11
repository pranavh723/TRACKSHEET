package com.google.android.gms.internal.ads;

import C3.c;
import G2.i;
import java.util.concurrent.ScheduledExecutorService;
import k4.a;
import k4.b;
import k4.e;

/* renamed from: com.google.android.gms.internal.ads.s  reason: case insensitive filesystem */
public final /* synthetic */ class C1666s implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16350r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f16351s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f16352t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f16353u;

    public /* synthetic */ C1666s(Object obj, int i6, long j, int i7) {
        this.f16350r = i7;
        this.f16353u = obj;
        this.f16351s = i6;
        this.f16352t = j;
    }

    public final void run() {
        switch (this.f16350r) {
            case 0:
                int i6 = So.f11890a;
                AE ae = ((MD) ((C0841Vb) this.f16353u).f12406t).f10801r.I;
                C1813vE j = ae.j((WF) ae.f8739d.f15510v);
                ae.i(j, 1018, new c(j, this.f16351s, this.f16352t));
                return;
            default:
                C1141g gVar = (C1141g) this.f16353u;
                int i7 = this.f16351s;
                long j5 = this.f16352t;
                synchronized (gVar) {
                    int i8 = i7 - 1;
                    i c2 = ((e) gVar.f14233d).c(3 - i8);
                    i b6 = ((b) gVar.f14234e).b();
                    W5.b.D(c2, b6).g((ScheduledExecutorService) gVar.f14236g, new a(gVar, c2, b6, j5, i8));
                }
                return;
        }
    }
}
