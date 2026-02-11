package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class Hp implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final C1907xd f10210a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f10211b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f10212c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f10213d;

    /* renamed from: e  reason: collision with root package name */
    public final C0710Cd f10214e;

    /* renamed from: f  reason: collision with root package name */
    public final int f10215f;

    /* renamed from: g  reason: collision with root package name */
    public final int f10216g;

    public Hp(C1907xd xdVar, boolean z3, boolean z6, C0710Cd cd, ScheduledExecutorService scheduledExecutorService, int i6, int i7) {
        this.f10210a = xdVar;
        this.f10211b = z3;
        this.f10212c = z6;
        this.f10214e = cd;
        this.f10213d = scheduledExecutorService;
        this.f10215f = i6;
        this.f10216g = i7;
    }

    public final int a() {
        return 50;
    }

    public final c e() {
        boolean z3;
        D7 d7 = H7.J6;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && this.f10212c) {
            return C7.t0(new C1918xo((String) null, 5));
        }
        if (this.f10216g == 2) {
            return C7.t0(new C1918xo((String) null, 5));
        }
        D7 d72 = H7.L6;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue()) {
            z3 = Arrays.asList(((String) f7.a(H7.M6)).split(",")).contains(String.valueOf(this.f10215f));
        } else {
            z3 = this.f10211b;
        }
        if (!z3) {
            return C7.t0(new C1918xo((String) null, 5));
        }
        C1662rw rwVar = C1662rw.f16339s;
        C1537p1 p1Var = new C1537p1(14);
        C0710Cd cd = this.f10214e;
        return C7.a0(C7.F0(C7.C0(rwVar, p1Var, cd), ((Long) C1807v8.f17160b.p()).longValue(), TimeUnit.MILLISECONDS, this.f10213d), Exception.class, new C1379lc(6, this), cd);
    }
}
