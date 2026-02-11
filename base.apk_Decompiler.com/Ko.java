package com.google.android.gms.internal.ads;

import L1.m;
import M1.b1;
import M1.r;
import N2.c;
import P1.H;
import P1.K;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;

public final class Ko implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10583a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10584b;

    /* renamed from: c  reason: collision with root package name */
    public final String f10585c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10586d;

    /* renamed from: e  reason: collision with root package name */
    public final C0853Wg f10587e;

    /* renamed from: f  reason: collision with root package name */
    public final Nq f10588f;

    /* renamed from: g  reason: collision with root package name */
    public final Dq f10589g;

    /* renamed from: h  reason: collision with root package name */
    public final H f10590h = m.f2706B.f2714g.d();

    /* renamed from: i  reason: collision with root package name */
    public final Wk f10591i;
    public final C0946bh j;

    public Ko(Context context, String str, String str2, C0853Wg wg, Nq nq, Dq dq, Wk wk, C0946bh bhVar, long j5) {
        this.f10583a = context;
        this.f10584b = str;
        this.f10585c = str2;
        this.f10587e = wg;
        this.f10588f = nq;
        this.f10589g = dq;
        this.f10591i = wk;
        this.j = bhVar;
        this.f10586d = j5;
    }

    public final int a() {
        return 12;
    }

    public final c e() {
        String str;
        Bundle bundle = new Bundle();
        this.f10591i.f12631a.put("seq_num", this.f10584b);
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue()) {
            Wk wk = this.f10591i;
            m.f2706B.j.getClass();
            wk.a("tsacc", String.valueOf(System.currentTimeMillis() - this.f10586d));
            Wk wk2 = this.f10591i;
            if (true != K.f(this.f10583a)) {
                str = "1";
            } else {
                str = "0";
            }
            wk2.a("foreground", str);
        }
        C0853Wg wg = this.f10587e;
        b1 b1Var = this.f10589g.f9374d;
        C1775ud udVar = wg.f12612s;
        synchronized (udVar.f16929d) {
            udVar.f16926a.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            udVar.j = elapsedRealtime;
            C1995zd zdVar = udVar.f16927b;
            synchronized (zdVar.f18013a) {
                zdVar.f18016d.a(b1Var, elapsedRealtime);
            }
        }
        bundle.putAll(this.f10588f.a());
        Context context = this.f10583a;
        String str2 = this.f10584b;
        String str3 = this.f10585c;
        H h6 = this.f10590h;
        Dq dq = this.f10589g;
        return C7.t0(new Lo(context, bundle, str2, str3, h6, dq.f9376f, this.j));
    }
}
