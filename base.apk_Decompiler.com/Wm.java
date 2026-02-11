package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import Q1.a;
import android.content.Context;
import java.util.concurrent.Executor;

public final class Wm implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final C1689sf f12636a;

    /* renamed from: b  reason: collision with root package name */
    public final Dk f12637b;

    /* renamed from: c  reason: collision with root package name */
    public final Dq f12638c;

    /* renamed from: d  reason: collision with root package name */
    public final Executor f12639d;

    /* renamed from: e  reason: collision with root package name */
    public final a f12640e;

    /* renamed from: f  reason: collision with root package name */
    public final C1940y9 f12641f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f12642g = ((Boolean) r.f3035d.f3038c.a(H7.F8)).booleanValue();

    /* renamed from: h  reason: collision with root package name */
    public final Em f12643h;

    /* renamed from: i  reason: collision with root package name */
    public final Wk f12644i;
    public final Yk j;

    public Wm(C1689sf sfVar, Context context, Executor executor, Dk dk, Dq dq, a aVar, C1940y9 y9Var, Em em, Wk wk, Yk yk) {
        this.f12636a = sfVar;
        this.f12639d = executor;
        this.f12637b = dk;
        this.f12638c = dq;
        this.f12640e = aVar;
        this.f12641f = y9Var;
        this.f12643h = em;
        this.f12644i = wk;
        this.j = yk;
    }

    public final c a(C1964yq yqVar, C1700sq sqVar) {
        Fi fi = new Fi(6, (byte) 0);
        C1662rw rwVar = C1662rw.f16339s;
        C0818Rg rg = new C0818Rg(this, sqVar, yqVar, fi, 2);
        Executor executor = this.f12639d;
        Wv E02 = C7.E0(rwVar, rg, executor);
        E02.a(new C1097f(4, fi), executor);
        return E02;
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        C1876wq wqVar = sqVar.f16628s;
        if (wqVar == null || wqVar.f17434a == null) {
            return false;
        }
        return true;
    }
}
