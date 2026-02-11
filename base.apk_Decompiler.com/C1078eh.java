package com.google.android.gms.internal.ads;

import B2.V;
import L1.m;
import M1.r;
import P1.H;
import Q1.a;
import W1.t;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.eh  reason: case insensitive filesystem */
public final class C1078eh implements Yh, Ii {

    /* renamed from: r  reason: collision with root package name */
    public final Context f14024r;

    /* renamed from: s  reason: collision with root package name */
    public final Dq f14025s;

    /* renamed from: t  reason: collision with root package name */
    public final a f14026t;

    /* renamed from: u  reason: collision with root package name */
    public final H f14027u;

    /* renamed from: v  reason: collision with root package name */
    public final C1651rl f14028v;

    /* renamed from: w  reason: collision with root package name */
    public final C1789ur f14029w;

    public C1078eh(Context context, Dq dq, a aVar, H h6, C1651rl rlVar, C1789ur urVar) {
        this.f14024r = context;
        this.f14025s = dq;
        this.f14026t = aVar;
        this.f14027u = h6;
        this.f14028v = rlVar;
        this.f14029w = urVar;
    }

    public final void E(C1964yq yqVar) {
    }

    public final void E0(C1423mc mcVar) {
        c();
    }

    public final void a(String str) {
    }

    public final void b(t tVar) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9982Y3)).booleanValue()) {
            c();
        }
    }

    public final void c() {
        String str;
        if (((Boolean) r.f3035d.f3038c.a(H7.f9976X3)).booleanValue()) {
            Dq dq = this.f14025s;
            C1819vd n6 = this.f14027u.n();
            V v6 = m.f2706B.f2717k;
            if (n6 != null) {
                v6.getClass();
                str = n6.f17213d;
            } else {
                str = null;
            }
            v6.p(this.f14024r, this.f14026t, false, n6, str, dq.f9376f, (C0719Df) null, this.f14029w, (Yk) null, (Long) null);
        }
        this.f14028v.b();
    }
}
