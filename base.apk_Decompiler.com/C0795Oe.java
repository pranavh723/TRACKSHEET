package com.google.android.gms.internal.ads;

import A.j;
import L1.m;
import Q1.a;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.TrafficStats;

/* renamed from: com.google.android.gms.internal.ads.Oe  reason: case insensitive filesystem */
public final /* synthetic */ class C0795Oe implements C0959bu {

    /* renamed from: A  reason: collision with root package name */
    public final /* synthetic */ j f11216A;

    /* renamed from: B  reason: collision with root package name */
    public final /* synthetic */ C1937y6 f11217B;

    /* renamed from: C  reason: collision with root package name */
    public final /* synthetic */ C1700sq f11218C;

    /* renamed from: D  reason: collision with root package name */
    public final /* synthetic */ C1788uq f11219D;
    public final /* synthetic */ Eq E;

    /* renamed from: F  reason: collision with root package name */
    public final /* synthetic */ Yk f11220F;

    /* renamed from: G  reason: collision with root package name */
    public final /* synthetic */ Em f11221G;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Context f11222r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0920b f11223s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f11224t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f11225u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ boolean f11226v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ T4 f11227w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ W7 f11228x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ a f11229y;

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ C1747tt f11230z;

    public /* synthetic */ C0795Oe(j jVar, a aVar, Context context, C0920b bVar, T4 t4, C1937y6 y6Var, W7 w7, Yk yk, Em em, C1700sq sqVar, C1788uq uqVar, Eq eq, C1747tt ttVar, String str, boolean z3, boolean z6) {
        this.f11222r = context;
        this.f11223s = bVar;
        this.f11224t = str;
        this.f11225u = z3;
        this.f11226v = z6;
        this.f11227w = t4;
        this.f11228x = w7;
        this.f11229y = aVar;
        this.f11230z = ttVar;
        this.f11216A = jVar;
        this.f11217B = y6Var;
        this.f11218C = sqVar;
        this.f11219D = uqVar;
        this.E = eq;
        this.f11220F = yk;
        this.f11221G = em;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.cf, android.content.MutableContextWrapper] */
    public final Object a() {
        C0920b bVar = this.f11223s;
        String str = this.f11224t;
        boolean z3 = this.f11225u;
        C1937y6 y6Var = this.f11217B;
        boolean z6 = this.f11226v;
        T4 t4 = this.f11227w;
        C1700sq sqVar = this.f11218C;
        W7 w7 = this.f11228x;
        C1747tt ttVar = this.f11230z;
        C1788uq uqVar = this.f11219D;
        Context context = this.f11222r;
        C1937y6 y6Var2 = y6Var;
        a aVar = this.f11229y;
        j jVar = this.f11216A;
        Eq eq = this.E;
        Yk yk = this.f11220F;
        boolean z7 = z6;
        Em em = this.f11221G;
        try {
            TrafficStats.setThreadStatsTag(264);
            Em em2 = em;
            int i6 = C0837Ue.f12210t0;
            Yk yk2 = yk;
            ? mutableContextWrapper = new MutableContextWrapper(context);
            mutableContextWrapper.setBaseContext(context);
            C0816Re re = new C0816Re(new C0837Ue(mutableContextWrapper, bVar, str, z3, t4, w7, aVar, ttVar, jVar, y6Var2, sqVar, uqVar, eq), yk2);
            m.f2706B.f2712e.getClass();
            C0816Re re2 = re;
            re2.setWebViewClient(new C0865Ye(re2, y6Var2, z7, new C0694Ab(re, re.g0(), new B7(re.getContext())), em2));
            re2.setWebChromeClient(new C0760Je(re2));
            return re2;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }
}
