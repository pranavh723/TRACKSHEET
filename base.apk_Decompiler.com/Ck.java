package com.google.android.gms.internal.ads;

import A.d;
import L1.a;
import L1.m;
import M1.r;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

public final class Ck {

    /* renamed from: a  reason: collision with root package name */
    public final C1691sh f9176a;

    /* renamed from: b  reason: collision with root package name */
    public final Bi f9177b;

    /* renamed from: c  reason: collision with root package name */
    public final Hh f9178c;

    /* renamed from: d  reason: collision with root package name */
    public final Oh f9179d;

    /* renamed from: e  reason: collision with root package name */
    public final Rh f9180e;

    /* renamed from: f  reason: collision with root package name */
    public final C1079ei f9181f;

    /* renamed from: g  reason: collision with root package name */
    public final Executor f9182g;

    /* renamed from: h  reason: collision with root package name */
    public final Ai f9183h;

    /* renamed from: i  reason: collision with root package name */
    public final C1295jg f9184i;
    public final a j;

    /* renamed from: k  reason: collision with root package name */
    public final C0849Wc f9185k;

    /* renamed from: l  reason: collision with root package name */
    public final T4 f9186l;

    /* renamed from: m  reason: collision with root package name */
    public final C0902ai f9187m;

    /* renamed from: n  reason: collision with root package name */
    public final C2004zm f9188n;

    /* renamed from: o  reason: collision with root package name */
    public final Qr f9189o;

    /* renamed from: p  reason: collision with root package name */
    public final Yk f9190p;

    /* renamed from: q  reason: collision with root package name */
    public final C0852Wf f9191q;

    /* renamed from: r  reason: collision with root package name */
    public final Gk f9192r;

    public Ck(C1691sh shVar, Hh hh, Oh oh, Rh rh, C1079ei eiVar, Executor executor, Ai ai, C1295jg jgVar, a aVar, C0849Wc wc, T4 t4, C0902ai aiVar, C2004zm zmVar, Qr qr, Yk yk, Bi bi, C0852Wf wf, Gk gk) {
        this.f9176a = shVar;
        this.f9178c = hh;
        this.f9179d = oh;
        this.f9180e = rh;
        this.f9181f = eiVar;
        this.f9182g = executor;
        this.f9183h = ai;
        this.f9184i = jgVar;
        this.j = aVar;
        this.f9185k = wc;
        this.f9186l = t4;
        this.f9187m = aiVar;
        this.f9188n = zmVar;
        this.f9189o = qr;
        this.f9190p = yk;
        this.f9177b = bi;
        this.f9191q = wf;
        this.f9192r = gk;
    }

    public static final C0731Fd b(C0767Ke ke, String str, String str2, Bundle bundle) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10040h2)).booleanValue()) {
            d.p(m.f2706B.j, bundle, "rendering-webview-load-html-start");
        }
        C0731Fd fd = new C0731Fd();
        ke.I().f12918x = new Xi(21, (Object) bundle, (Object) fd);
        ke.U0(str, str2);
        return fd;
    }

    public final void a(C0767Ke ke, boolean z3, C1940y9 y9Var, Bundle bundle) {
        R4 r42;
        C0767Ke ke2 = ke;
        Bundle bundle2 = bundle;
        D7 d7 = H7.f10040h2;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            d.p(m.f2706B.j, bundle2, "rendering-configure-webview-start");
        }
        C0865Ye I = ke2.I();
        C2002zk zkVar = new C2002zk(this);
        Ak ak = new Ak(this);
        C1387lk lkVar = new C1387lk(2, this);
        X4 x42 = new X4(21, (Object) this);
        Oh oh = this.f9179d;
        Rh rh = this.f9180e;
        a aVar = this.j;
        C0849Wc wc = this.f9185k;
        C2004zm zmVar = this.f9188n;
        C2004zm zmVar2 = zmVar;
        Qr qr = this.f9189o;
        boolean z6 = z3;
        C1940y9 y9Var2 = y9Var;
        I.k(zkVar, oh, rh, ak, lkVar, z6, y9Var2, aVar, x42, wc, zmVar2, qr, this.f9190p, (C1896x9) null, this.f9177b, (C1457n9) null, (C1457n9) null, (C1896x9) null, this.f9191q);
        ke2.setOnTouchListener(new Bk(this));
        ke2.setOnClickListener(new C1861wb(1, this));
        D7 d72 = H7.f9858F2;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue() && (r42 = this.f9186l.f11951b) != null) {
            r42.b(ke2.L());
        }
        Ai ai = this.f9183h;
        Executor executor = this.f9182g;
        ai.k1(ke2, executor);
        ai.k1(new Xj(ke2, 2), executor);
        ai.m1(ke2.L());
        ke2.l0("/trackActiveViewUnit", new C1720t9(5, this, ke2));
        C1295jg jgVar = this.f9184i;
        jgVar.getClass();
        jgVar.f14688A = new WeakReference(ke2);
        if (((Boolean) f7.a(d7)).booleanValue()) {
            d.p(m.f2706B.j, bundle2, "rendering-configure-webview-end");
        }
    }
}
