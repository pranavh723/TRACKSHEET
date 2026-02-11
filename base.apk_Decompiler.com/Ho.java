package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import V4.i;
import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class Ho implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final C1907xd f10205a;

    /* renamed from: b  reason: collision with root package name */
    public final i f10206b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledExecutorService f10207c;

    /* renamed from: d  reason: collision with root package name */
    public final C0710Cd f10208d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f10209e;

    public Ho(Context context, C1907xd xdVar, ScheduledExecutorService scheduledExecutorService, C0710Cd cd) {
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9975X2)).booleanValue()) {
            this.f10206b = new i(context, 28);
        }
        this.f10209e = context;
        this.f10205a = xdVar;
        this.f10207c = scheduledExecutorService;
        this.f10208d = cd;
    }

    public final int a() {
        return 11;
    }

    public final c e() {
        G2.i iVar;
        D7 d7 = H7.f9950T2;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            if (!((Boolean) rVar.f3038c.a(H7.f9981Y2)).booleanValue()) {
                if (!((Boolean) rVar.f3038c.a(H7.f9956U2)).booleanValue()) {
                    return C7.C0(I7.f(this.f10206b.k()), new C1537p1(11), C0724Ed.f9487g);
                }
                if (((Boolean) rVar.f3038c.a(H7.f9975X2)).booleanValue()) {
                    C1766uB.m(this.f10209e, false);
                    synchronized (C1766uB.f16899u) {
                        iVar = C1766uB.f16897s;
                    }
                } else {
                    iVar = this.f10206b.k();
                }
                if (iVar == null) {
                    return C7.t0(new Io((String) null, -1, 0));
                }
                c E02 = C7.E0(I7.f(iVar), new C0789Nf(10), C0724Ed.f9487g);
                if (((Boolean) rVar.f3038c.a(H7.f9963V2)).booleanValue()) {
                    E02 = C7.F0(E02, ((Long) rVar.f3038c.a(H7.f9970W2)).longValue(), TimeUnit.MILLISECONDS, this.f10207c);
                }
                return C7.a0(E02, Exception.class, new C1379lc(4, this), this.f10208d);
            }
        }
        return C7.t0(new Io((String) null, -1, 0));
    }
}
