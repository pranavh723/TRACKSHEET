package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import Q1.a;
import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.mn  reason: case insensitive filesystem */
public final class C1434mn implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15288a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Context f15289b;

    /* renamed from: c  reason: collision with root package name */
    public final Dk f15290c;

    /* renamed from: d  reason: collision with root package name */
    public final Dq f15291d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f15292e;

    /* renamed from: f  reason: collision with root package name */
    public final a f15293f;

    /* renamed from: g  reason: collision with root package name */
    public final C1940y9 f15294g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f15295h;

    /* renamed from: i  reason: collision with root package name */
    public final Em f15296i;
    public final Wk j;

    /* renamed from: k  reason: collision with root package name */
    public final Yk f15297k;

    /* renamed from: l  reason: collision with root package name */
    public final Object f15298l;

    public C1434mn(Context context, a aVar, Dq dq, Executor executor, C1953yf yfVar, Dk dk, C1940y9 y9Var, Em em, Wk wk, Yk yk) {
        this.f15289b = context;
        this.f15291d = dq;
        this.f15298l = yfVar;
        this.f15292e = executor;
        this.f15293f = aVar;
        this.f15290c = dk;
        this.f15294g = y9Var;
        this.f15295h = ((Boolean) r.f3035d.f3038c.a(H7.F8)).booleanValue();
        this.f15296i = em;
        this.j = wk;
        this.f15297k = yk;
    }

    public final c a(C1964yq yqVar, C1700sq sqVar) {
        switch (this.f15288a) {
            case 0:
                C1964yq yqVar2 = yqVar;
                Fi fi = new Fi(6, (byte) 0);
                C1662rw rwVar = C1662rw.f16339s;
                C0818Rg rg = new C0818Rg(this, sqVar, yqVar2, fi, 6);
                Executor executor = this.f15292e;
                Wv E02 = C7.E0(rwVar, rg, executor);
                E02.a(new C1097f(5, fi), executor);
                return E02;
            default:
                Fi fi2 = new Fi(6, (byte) 0);
                C1662rw rwVar2 = C1662rw.f16339s;
                C0818Rg rg2 = new C0818Rg(this, sqVar, yqVar, fi2, 8);
                Executor executor2 = this.f15292e;
                Wv E03 = C7.E0(rwVar2, rg2, executor2);
                E03.a(new C1097f(6, fi2), executor2);
                return E03;
        }
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        switch (this.f15288a) {
            case 0:
                C1876wq wqVar = sqVar.f16628s;
                if (wqVar == null || wqVar.f17434a == null) {
                    return false;
                }
                return true;
            default:
                C1876wq wqVar2 = sqVar.f16628s;
                if (wqVar2 == null || wqVar2.f17434a == null) {
                    return false;
                }
                return true;
        }
    }

    public C1434mn(Context context, a aVar, Dq dq, Executor executor, C0698Af af, Dk dk, C1940y9 y9Var, Em em, Wk wk, Yk yk) {
        this.f15289b = context;
        this.f15291d = dq;
        this.f15298l = af;
        this.f15292e = executor;
        this.f15293f = aVar;
        this.f15290c = dk;
        this.f15294g = y9Var;
        this.f15295h = ((Boolean) r.f3035d.f3038c.a(H7.F8)).booleanValue();
        this.f15296i = em;
        this.j = wk;
        this.f15297k = yk;
    }
}
