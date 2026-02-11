package com.google.android.gms.internal.ads;

import A.j;
import M1.r;
import Q1.a;
import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import w2.C2770b;

/* renamed from: com.google.android.gms.internal.ads.nk  reason: case insensitive filesystem */
public final class C1475nk implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final j f15421a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f15422b;

    /* renamed from: c  reason: collision with root package name */
    public final Yk f15423c;

    /* renamed from: d  reason: collision with root package name */
    public final C2004zm f15424d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f15425e;

    /* renamed from: f  reason: collision with root package name */
    public final T4 f15426f;

    /* renamed from: g  reason: collision with root package name */
    public final a f15427g;

    /* renamed from: h  reason: collision with root package name */
    public final Qr f15428h;

    /* renamed from: i  reason: collision with root package name */
    public final Em f15429i;
    public final Eq j;

    public C1475nk(Context context, Executor executor, T4 t4, a aVar, j jVar, C2004zm zmVar, Qr qr, Yk yk, Em em, Eq eq) {
        this.f15422b = context;
        this.f15425e = executor;
        this.f15426f = t4;
        this.f15427g = aVar;
        this.f15421a = jVar;
        this.f15424d = zmVar;
        this.f15428h = qr;
        this.f15423c = yk;
        this.f15429i = em;
        this.j = eq;
    }

    public final Object call() {
        C1563pk pkVar = new C1563pk(this);
        synchronized (pkVar) {
            D7 d7 = H7.f9904M3;
            Xv C02 = C7.C0(C7.z0(new C2770b(pkVar.f15957c, pkVar.f15960f, pkVar.f15961g, pkVar.f15956b, pkVar.f15964k, pkVar.f15965l, pkVar.f15958d, (String) r.f3035d.f3038c.a(d7)), C0724Ed.f9486f), new C1379lc(1, pkVar), pkVar.f15959e);
            pkVar.f15966m = C02;
            C7.n(C02, "NativeJavascriptExecutor.initializeEngine");
        }
        return pkVar;
    }
}
