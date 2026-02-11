package com.google.android.gms.internal.ads;

import C3.f;
import M1.e1;
import M1.r;
import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.sg  reason: case insensitive filesystem */
public final class C1690sg extends C0776Lg {
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final View f16541k;

    /* renamed from: l  reason: collision with root package name */
    public final C0767Ke f16542l;

    /* renamed from: m  reason: collision with root package name */
    public final C1744tq f16543m;

    /* renamed from: n  reason: collision with root package name */
    public final C0769Kg f16544n;

    /* renamed from: o  reason: collision with root package name */
    public final C1737tj f16545o;

    /* renamed from: p  reason: collision with root package name */
    public final Di f16546p;

    /* renamed from: q  reason: collision with root package name */
    public final C1329kD f16547q;

    /* renamed from: r  reason: collision with root package name */
    public final Executor f16548r;

    /* renamed from: s  reason: collision with root package name */
    public e1 f16549s;

    public C1690sg(f fVar, Context context, C1744tq tqVar, View view, C0767Ke ke, C0769Kg kg, C1737tj tjVar, Di di, C1329kD kDVar, Executor executor) {
        super(fVar);
        this.j = context;
        this.f16541k = view;
        this.f16542l = ke;
        this.f16543m = tqVar;
        this.f16544n = kg;
        this.f16545o = tjVar;
        this.f16546p = di;
        this.f16547q = kDVar;
        this.f16548r = executor;
    }

    public final void a() {
        this.f16548r.execute(new O4(21, (Object) this));
        super.a();
    }

    public final int b() {
        D7 d7 = H7.E7;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && this.f10695b.f16608g0) {
            if (!((Boolean) rVar.f3038c.a(H7.F7)).booleanValue()) {
                return 0;
            }
        }
        return ((C1788uq) this.f10694a.f17901b.f13672t).f17078c;
    }

    public final C1744tq c() {
        e1 e1Var = this.f16549s;
        if (e1Var == null) {
            C1700sq sqVar = this.f10695b;
            if (sqVar.f16600c0) {
                for (String str : sqVar.f16595a) {
                    if (str == null || !str.contains("FirstParty")) {
                    }
                }
                View view = this.f16541k;
                return new C1744tq(view.getWidth(), false, view.getHeight());
            }
            return (C1744tq) sqVar.f16626r.get(0);
        } else if (e1Var.f2976z) {
            return new C1744tq(-3, true, 0);
        } else {
            return new C1744tq(e1Var.f2972v, false, e1Var.f2969s);
        }
    }
}
